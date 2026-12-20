package com.example.theloup.ui.screens.activity

import android.content.Context
import android.content.Intent
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModel
import com.example.theloup.domain.model.ActivityType
import com.example.theloup.tracking.TrackingService
import com.example.theloup.tracking.TrackingSnapshot
import com.example.theloup.tracking.TrackingStateHolder
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

/**
 * Управляет записью через [TrackingService].
 * Вся логика GPS/таймера живёт в foreground-сервисе, а ViewModel только
 * транслирует команды и состояние — это переживает пересоздание Activity.
 */
@HiltViewModel
class ActivityViewModel @Inject constructor(
    private val stateHolder: TrackingStateHolder,
    @ApplicationContext private val context: Context
) : ViewModel() {

    val state: StateFlow<TrackingSnapshot> = stateHolder.state
    fun setActivityType(type: ActivityType) {
        stateHolder.setActivityType(type)
    }

    fun startTracking() {
        val intent = Intent(context, TrackingService::class.java).apply {
            action = TrackingService.ACTION_START
            putExtra(TrackingService.EXTRA_ACTIVITY_TYPE, stateHolder.state.value.activityType.name)
        }
        try {
            ContextCompat.startForegroundService(context, intent)
        } catch (_: Exception) {
            // На Android 12+ запуск FGS из фона запрещён — пользователь увидит, что запись не началась.
            stateHolder.resetValues()
        }
    }

    fun stopTracking() {
        val intent = Intent(context, TrackingService::class.java).apply {
            action = TrackingService.ACTION_STOP
        }
        try {
            context.startService(intent)
        } catch (_: Exception) {
            stateHolder.resetValues()
        }
    }
    fun discardTracking() {
        val intent = Intent(context, TrackingService::class.java).apply {
            action = TrackingService.ACTION_DISCARD
        }
        try {
            context.startService(intent)
        } catch (_: Exception) {
            stateHolder.resetValues()
        }
    }
}

