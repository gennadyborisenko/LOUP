package com.example.theloup.ui.screens.activity

import android.annotation.SuppressLint
import android.location.Location
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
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
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.time.LocalDateTime
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class ActivityViewModel @Inject constructor(
    private val repository: ActivityRepository,
    private val shoesRepository: ShoesRepository,
    private val fusedLocationClient: FusedLocationProviderClient
) : ViewModel() {

    private val _isTracking = MutableStateFlow(false)
    val isTracking: StateFlow<Boolean> = _isTracking.asStateFlow()

    private val _currentDistance = MutableStateFlow(0.0) // метры
    val currentDistance: StateFlow<Double> = _currentDistance.asStateFlow()

    private val _duration = MutableStateFlow(0L) // секунды
    val duration: StateFlow<Long> = _duration.asStateFlow()

    private val _activityType = MutableStateFlow(ActivityType.RUNNING)
    val activityType: StateFlow<ActivityType> = _activityType.asStateFlow()

    private var startTime: Long = 0L
    private var lastLocation: Location? = null
    private val routePoints = mutableListOf<LocationPoint>()

    private val locationCallback = object : LocationCallback() {
        override fun onLocationResult(result: LocationResult) {
            result.lastLocation?.let { loc ->
                lastLocation?.let { prev ->
                    _currentDistance.value += prev.distanceTo(loc)
                }
                lastLocation = loc
                routePoints.add(
                    LocationPoint(
                        latitude = loc.latitude,
                        longitude = loc.longitude,
                        altitude = loc.altitude,
                        timestamp = loc.time
                    )
                )
            }
        }
    }

    init {
        // Тикер длительности
        viewModelScope.launch {
            while (isActive) {
                if (_isTracking.value && startTime > 0) {
                    _duration.value = (System.currentTimeMillis() - startTime) / 1000
                }
                delay(1_000)
            }
        }
    }

    fun setActivityType(type: ActivityType) {
        _activityType.value = type
    }

    @SuppressLint("MissingPermission")
    fun startTracking() {
        if (_isTracking.value) return
        _isTracking.value = true
        startTime = System.currentTimeMillis()
        _currentDistance.value = 0.0
        _duration.value = 0L
        routePoints.clear()
        lastLocation = null

        val request = LocationRequest.Builder(
            Priority.PRIORITY_HIGH_ACCURACY,
            UPDATE_INTERVAL_MS
        ).setMinUpdateIntervalMillis(MIN_UPDATE_INTERVAL_MS).build()

        try {
            fusedLocationClient.requestLocationUpdates(
                request,
                locationCallback,
                null
            )
        } catch (e: SecurityException) {
            _isTracking.value = false
        }
    }

    fun stopTracking(save: Boolean = true) {
        if (!_isTracking.value) return
        _isTracking.value = false
        fusedLocationClient.removeLocationUpdates(locationCallback)

        if (save && _duration.value > 0) {
            saveActivity()
        }
    }

    fun discardTracking() {
        stopTracking(save = false)
        _currentDistance.value = 0.0
        _duration.value = 0L
        routePoints.clear()
    }

    private fun saveActivity() {
        val activity = Activity(
            id = UUID.randomUUID().toString(),
            type = _activityType.value,
            date = LocalDateTime.now(),
            duration = _duration.value,
            distance = _currentDistance.value,
            calories = calculateCalories(),
            route = routePoints.toList().ifEmpty { null }
        )
        viewModelScope.launch {
            repository.saveActivity(activity)
            addMileageToActiveShoes(activity.distance / 1000.0)
        }
    }

    /** Начисляет километраж на первую активную пару обуви. */
    private suspend fun addMileageToActiveShoes(km: Double) {
        if (km <= 0.0) return
        val job = viewModelScope.launch {
            shoesRepository.getActiveShoes().collect { activeShoes ->
                activeShoes.firstOrNull()?.let { shoes ->
                    shoesRepository.addMileage(shoes.id, km)
                }
                // Нужна только первая эмиссия
                cancel()
            }
        }
        job.join()
    }

    /** Упрощённая формула: ~60 ккал на км для бега, коэффициент по типу. */
    private fun calculateCalories(): Int {
        val km = _currentDistance.value / 1000.0
        val factor = when (_activityType.value) {
            ActivityType.RUNNING -> 60
            ActivityType.CYCLING -> 40
            ActivityType.SKIING -> 70
            ActivityType.CANICROSS -> 65
            ActivityType.SKIJORING -> 75
        }
        return (km * factor).toInt()
    }

    companion object {
        private const val UPDATE_INTERVAL_MS = 2_000L
        private const val MIN_UPDATE_INTERVAL_MS = 1_000L
    }
}
