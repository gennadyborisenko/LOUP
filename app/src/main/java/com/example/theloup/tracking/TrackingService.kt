package com.example.theloup.tracking


import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Intent
import android.content.pm.PackageManager
import android.content.pm.ServiceInfo
import android.location.Location
import android.os.Build
import android.os.IBinder
import android.os.Looper
import android.os.SystemClock
import androidx.core.app.NotificationCompat
import androidx.core.app.ServiceCompat
import androidx.core.content.ContextCompat
import com.example.theloup.MainActivity
import com.example.theloup.R
import com.example.theloup.data.repository.ActivityRepository
import com.example.theloup.data.repository.ShoesRepository
import com.example.theloup.domain.model.Activity
import com.example.theloup.domain.model.ActivityType
import com.example.theloup.domain.model.LocationPoint
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationResult
import com.google.android.gms.location.Priority
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.time.LocalDateTime
import java.util.Locale
import java.util.UUID
import javax.inject.Inject

/**
 * Foreground-сервис записи тренировки.
 * Держит GPS и таймер в фоне, переживает сворачивание приложения.
 */
@AndroidEntryPoint
class TrackingService : Service() {

    @Inject
    lateinit var fusedLocationClient: FusedLocationProviderClient

    @Inject
    lateinit var activityRepository: ActivityRepository

    @Inject
    lateinit var shoesRepository: ShoesRepository

    @Inject
    lateinit var stateHolder: TrackingStateHolder

    private val serviceScope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)

    private var timerJob: Job? = null
    private var isTracking = false
    private var startElapsedRealtime = 0L
    private var startDate: LocalDateTime = LocalDateTime.now()
    private var distanceMeters = 0.0
    private var lastLocation: Location? = null
    private var requestedActivityType: ActivityType? = null
    private val routePoints = mutableListOf<LocationPoint>()

    private val locationCallback = object : LocationCallback() {
        override fun onLocationResult(result: LocationResult) {
            result.locations.forEach { location -> onNewLocation(location) }
        }
    }

    override fun onCreate() {
        super.onCreate()
        createNotificationChannel()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            ACTION_START -> startTracking(intent.getStringExtra(EXTRA_ACTIVITY_TYPE))
            ACTION_STOP -> stopTracking(save = true)
            ACTION_DISCARD -> stopTracking(save = false)
            else -> if (!isTracking) stopSelf()
        }
        return START_STICKY
    }

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onDestroy() {
        timerJob?.cancel()
        if (isTracking) {
            fusedLocationClient.removeLocationUpdates(locationCallback)
            stateHolder.stop()
        }
        serviceScope.cancel()
        super.onDestroy()
    }

    private fun startTracking(activityTypeName: String? = null) {
        if (isTracking) return

        if (!hasLocationPermission()) {
            stateHolder.resetValues()
            stopSelf()
            return
        }

        isTracking = true
        startElapsedRealtime = SystemClock.elapsedRealtime()
        startDate = LocalDateTime.now()
        distanceMeters = 0.0
        lastLocation = null
        routePoints.clear()
        val requestedType = activityTypeName
            ?.let { name -> ActivityType.entries.firstOrNull { it.name == name } }
        requestedActivityType = requestedType
        stateHolder.start(requestedType)

        if (!startForegroundSafely()) {
            isTracking = false
            stateHolder.resetValues()
            stopSelf()
            return
        }

        try {
            val request = LocationRequest.Builder(
                Priority.PRIORITY_HIGH_ACCURACY,
                UPDATE_INTERVAL_MS
            )
                .setMinUpdateIntervalMillis(MIN_UPDATE_INTERVAL_MS)
                .setMinUpdateDistanceMeters(0f)
                .build()
            fusedLocationClient.requestLocationUpdates(
                request,
                locationCallback,
                Looper.getMainLooper()
            )
        } catch (_: SecurityException) {
            isTracking = false
            stateHolder.resetValues()
            stopForegroundSafely()
            stopSelf()
            return
        }

        timerJob?.cancel()
        timerJob = serviceScope.launch {
            while (isActive && isTracking) {
                val elapsed = (SystemClock.elapsedRealtime() - startElapsedRealtime) / 1000
                stateHolder.updateDuration(elapsed)
                updateNotification()
                delay(1_000)
            }
        }
    }

    private fun onNewLocation(location: Location) {
        if (!isTracking) return
        if (location.hasAccuracy() && location.accuracy > MAX_ACCURACY_METERS) return

        val previous = lastLocation
        if (previous != null) {
            val deltaSeconds = (location.time - previous.time) / 1000.0
            if (deltaSeconds > 0.0) {
                val segment = previous.distanceTo(location)
                // Отсекаем явные GPS-скачки, но не теряем нормальные участки.
                if (segment in MIN_SEGMENT_METERS..MAX_SEGMENT_METERS) {
                    distanceMeters += segment
                    stateHolder.updateDistance(distanceMeters)
                }
            }
        }

        lastLocation = location
        routePoints.add(
            LocationPoint(
                latitude = location.latitude,
                longitude = location.longitude,
                altitude = if (location.hasAltitude()) location.altitude else null,
                timestamp = location.time
            )
        )
    }

    private fun stopTracking(save: Boolean) {
        if (!isTracking) {
            stopSelf()
            return
        }
        isTracking = false
        timerJob?.cancel()
        fusedLocationClient.removeLocationUpdates(locationCallback)
        stateHolder.stop()

        val snapshotType = requestedActivityType ?: stateHolder.state.value.activityType
        // Считаем длительность по монотонным часам, а не только по тикам таймера:
        // так запись не потеряет время, даже если UI/тикер был приостановлен системой.
        val elapsedSinceStart = ((SystemClock.elapsedRealtime() - startElapsedRealtime) / 1000)
            .coerceAtLeast(0L)
        val durationSeconds = maxOf(elapsedSinceStart, stateHolder.state.value.durationSeconds)
        val distanceMetersSnapshot = stateHolder.state.value.distanceMeters
        val routeSnapshot = routePoints.toList()
        val startedAt = startDate

        val shouldSave = save && durationSeconds > 0
        serviceScope.launch {
            try {
                if (shouldSave) {
                    saveActivity(
                        type = snapshotType,
                        startedAt = startedAt,
                        durationSeconds = durationSeconds,
                        distanceMeters = distanceMetersSnapshot,
                        route = routeSnapshot
                    )
                }
            } catch (_: Exception) {
                // Не даём исключению уронить сервис; пользователь увидит, что запись завершена.
            } finally {
                requestedActivityType = null
                stopForegroundSafely()
                stateHolder.resetValues()
                stopSelf()
            }
        }
    }

    private suspend fun saveActivity(
        type: ActivityType,
        startedAt: LocalDateTime,
        durationSeconds: Long,
        distanceMeters: Double,
        route: List<LocationPoint>
    ) = withContext(Dispatchers.IO) {
        val km = distanceMeters / 1000.0
        val activity = Activity(
            id = UUID.randomUUID().toString(),
            type = type,
            date = startedAt,
            duration = durationSeconds,
            distance = distanceMeters,
            calories = calculateCalories(type, km),
            route = route.ifEmpty { null }
        )
        activityRepository.saveActivity(activity)

        if (km > 0.0) {
            val activeShoes = shoesRepository.getActiveShoes().first()
            activeShoes.firstOrNull()?.let { shoes ->
                shoesRepository.addMileage(shoes.id, km)
            }
        }
    }

    private fun calculateCalories(type: ActivityType, km: Double): Int {
        val factor = when (type) {
            ActivityType.RUNNING -> 60
            ActivityType.CYCLING -> 40
            ActivityType.SKIING -> 70
            ActivityType.CANICROSS -> 65
            ActivityType.SKIJORING -> 75
        }
        return (km * factor).toInt()
    }

    private fun hasLocationPermission(): Boolean {
        val fine = ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
        val coarse = ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.ACCESS_COARSE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
        return fine || coarse
    }

    private fun startForegroundSafely(): Boolean {
        return try {
            val notification = buildNotification()
            ServiceCompat.startForeground(
                this,
                NOTIFICATION_ID,
                notification,
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                    ServiceInfo.FOREGROUND_SERVICE_TYPE_LOCATION
                } else {
                    0
                }
            )
            true
        } catch (_: Exception) {
            false
        }
    }

    private fun stopForegroundSafely() {
        try {
            ServiceCompat.stopForeground(this, ServiceCompat.STOP_FOREGROUND_REMOVE)
        } catch (_: Exception) {
            // Сервис уже мог быть остановлен системой.
        }
    }

    private fun updateNotification() {
        if (!isTracking) return
        val manager = getSystemService(NotificationManager::class.java) ?: return
        try {
            manager.notify(NOTIFICATION_ID, buildNotification())
        } catch (_: Exception) {
            // Нет разрешения на уведомления — запись всё равно продолжается.
        }
    }

    private fun buildNotification() = NotificationCompat.Builder(this, CHANNEL_ID)
        .setSmallIcon(R.drawable.ic_stat_loup)
        .setContentTitle("LOUP · Запись тренировки")
        .setContentText(
            String.format(
                Locale.US,
                "%.2f км · %s",
                stateHolder.state.value.distanceMeters / 1000.0,
                formatDuration(stateHolder.state.value.durationSeconds)
            )
        )
        .setContentIntent(
            PendingIntent.getActivity(
                this,
                0,
                Intent(this, MainActivity::class.java),
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
        )
        .setOngoing(true)
        .setOnlyAlertOnce(true)
        .setPriority(NotificationCompat.PRIORITY_LOW)
        .addAction(
            0,
            "Остановить",
            PendingIntent.getService(
                this,
                1,
                Intent(this, TrackingService::class.java).setAction(ACTION_STOP),
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
        )
        .build()

    private fun createNotificationChannel() {
        val manager = getSystemService(NotificationManager::class.java) ?: return
        val channel = NotificationChannel(
            CHANNEL_ID,
            "Запись тренировки",
            NotificationManager.IMPORTANCE_LOW
        ).apply {
            description = "Показывает текущий прогресс GPS-тренировки"
        }
        manager.createNotificationChannel(channel)
    }

    private fun formatDuration(seconds: Long): String {
        val h = seconds / 3600
        val m = (seconds % 3600) / 60
        val s = seconds % 60
        return if (h > 0) "%d:%02d:%02d".format(h, m, s) else "%02d:%02d".format(m, s)
    }

    companion object {
        const val ACTION_START = "com.example.theloup.action.START_TRACKING"
        const val ACTION_STOP = "com.example.theloup.action.STOP_TRACKING"
        const val ACTION_DISCARD = "com.example.theloup.action.DISCARD_TRACKING"
        const val EXTRA_ACTIVITY_TYPE = "extra_activity_type"

        private const val NOTIFICATION_ID = 1001
        private const val TAG = "TrackingService"
        private const val CHANNEL_ID = "tracking_channel"
        private const val UPDATE_INTERVAL_MS = 2_000L
        private const val MIN_UPDATE_INTERVAL_MS = 1_000L
        private const val MAX_ACCURACY_METERS = 60f
        private const val MIN_SEGMENT_METERS = 0.5
        private const val MAX_SEGMENT_METERS = 150.0
    }
}

