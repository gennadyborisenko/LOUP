package com.example.theloup.ui.screens.wellbeing

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.theloup.data.repository.WellbeingRepository
import com.example.theloup.domain.model.TrainingRecommendation
import com.example.theloup.domain.model.Wellbeing
import com.example.theloup.domain.usecase.TrainingRecommendationUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate
import javax.inject.Inject

@HiltViewModel
class WellbeingViewModel @Inject constructor(
    private val repository: WellbeingRepository,
    private val recommendationUseCase: TrainingRecommendationUseCase
) : ViewModel() {

    private val today: LocalDate = LocalDate.now()

    val todayEntry: StateFlow<Wellbeing?> = repository.getByDate(today)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    val recommendation: StateFlow<TrainingRecommendation?> = todayEntry
        .map { entry -> entry?.let { recommendationUseCase(it) } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    private val _savedTick = MutableStateFlow(0)
    val savedTick: StateFlow<Int> = _savedTick.asStateFlow()

    fun save(
        sleepHours: Float,
        sleepQuality: Int,
        energyLevel: Int,
        stressLevel: Int,
        muscleSoreness: Int,
        hasCold: Boolean,
        hasInjury: Boolean,
        injuryDescription: String,
        notes: String
    ) {
        viewModelScope.launch {
            repository.save(
                Wellbeing(
                    epochDay = today.toEpochDay(),
                    sleepHours = sleepHours,
                    sleepQuality = sleepQuality,
                    energyLevel = energyLevel,
                    stressLevel = stressLevel,
                    muscleSoreness = muscleSoreness,
                    hasCold = hasCold,
                    hasInjury = hasInjury,
                    injuryDescription = injuryDescription.trim(),
                    notes = notes.trim()
                )
            )
            _savedTick.value += 1
        }
    }
}
