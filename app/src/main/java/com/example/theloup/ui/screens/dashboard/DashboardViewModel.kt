package com.example.theloup.ui.screens.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.theloup.data.repository.ActivityRepository
import com.example.theloup.data.repository.EventRepository
import com.example.theloup.domain.model.Activity
import com.example.theloup.domain.model.Event
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import java.time.LocalDate
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    activityRepository: ActivityRepository,
    eventRepository: EventRepository
) : ViewModel() {

    val totalDistance: StateFlow<Double> = activityRepository.getTotalDistance()
        .stateIn(viewModelScope, SharingStarted.Lazily, 0.0)

    val totalDuration: StateFlow<Long> = activityRepository.getTotalDuration()
        .stateIn(viewModelScope, SharingStarted.Lazily, 0L)

    val totalCalories: StateFlow<Int> = activityRepository.getTotalCalories()
        .stateIn(viewModelScope, SharingStarted.Lazily, 0)

    val activityCount: StateFlow<Int> = activityRepository.getActivityCount()
        .stateIn(viewModelScope, SharingStarted.Lazily, 0)

    val recentActivities: StateFlow<List<Activity>> = activityRepository
        .getRecentActivities(limit = 5)
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    /** Ближайшие события (сегодня и позже). */
    val upcomingEvents: StateFlow<List<Event>> = eventRepository.getAllEvents()
        .map { list -> list.filter { !it.date.isBefore(LocalDate.now()) }.take(3) }
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
}
