package com.example.theloup.tracking

import com.example.theloup.domain.model.ActivityType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject
import javax.inject.Singleton

data class TrackingSnapshot(
    val isTracking: Boolean = false,
    val distanceMeters: Double = 0.0,
    val durationSeconds: Long = 0L,
    val activityType: ActivityType = ActivityType.RUNNING
)

/**
 * Общее состояние записи тренировки между сервисом и UI.
 * Живёт в течение процесса и переживает пересоздание Activity/ViewModel.
 */
@Singleton
class TrackingStateHolder @Inject constructor() {

    private val _state = MutableStateFlow(TrackingSnapshot())
    val state: StateFlow<TrackingSnapshot> = _state.asStateFlow()

    fun setActivityType(type: ActivityType) {
        _state.update { snapshot ->
            if (snapshot.isTracking) snapshot else snapshot.copy(activityType = type)
        }
    }

    fun start(type: ActivityType? = null) {
        _state.update { snapshot ->
            snapshot.copy(
                isTracking = true,
                distanceMeters = 0.0,
                durationSeconds = 0L,
                activityType = type ?: snapshot.activityType
            )
        }
    }

    fun updateDistance(meters: Double) {
        _state.update { it.copy(distanceMeters = meters.coerceAtLeast(0.0)) }
    }

    fun updateDuration(seconds: Long) {
        _state.update { it.copy(durationSeconds = seconds.coerceAtLeast(0L)) }
    }

    fun stop() {
        _state.update { it.copy(isTracking = false) }
    }

    fun resetValues() {
        _state.update { snapshot ->
            snapshot.copy(
                isTracking = false,
                distanceMeters = 0.0,
                durationSeconds = 0L
            )
        }
    }
}

