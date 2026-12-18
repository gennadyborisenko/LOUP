package com.example.theloup.ui.screens.competitions

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.theloup.domain.model.RunningEvent
import com.example.theloup.domain.usecase.GetCompetitionsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface CompetitionsUiState {
    data object Loading : CompetitionsUiState
    data class Success(val events: List<RunningEvent>) : CompetitionsUiState
    data class Error(val message: String) : CompetitionsUiState
}

@HiltViewModel
class CompetitionsViewModel @Inject constructor(
    private val getCompetitions: GetCompetitionsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<CompetitionsUiState>(CompetitionsUiState.Loading)
    val uiState: StateFlow<CompetitionsUiState> = _uiState.asStateFlow()

    init {
        loadEvents()
    }

    fun loadEvents() {
        viewModelScope.launch {
            _uiState.value = CompetitionsUiState.Loading
            getCompetitions().fold(
                onSuccess = { _uiState.value = CompetitionsUiState.Success(it) },
                onFailure = {
                    _uiState.value =
                        CompetitionsUiState.Error(it.message ?: "Ошибка загрузки")
                }
            )
        }
    }
}
