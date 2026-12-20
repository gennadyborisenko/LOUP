package com.example.theloup.ui.screens.competitions

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.theloup.domain.model.RunningEvent
import com.example.theloup.domain.usecase.GetCompetitionsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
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

    private var loadJob: Job? = null

    init {
        loadEvents()
    }

    fun loadEvents() {
        // Не даём повторным нажатиям «Обновить» копить параллельные запросы
        loadJob?.cancel()
        loadJob = viewModelScope.launch {
            _uiState.value = CompetitionsUiState.Loading
            try {
            getCompetitions().fold(
                onSuccess = { _uiState.value = CompetitionsUiState.Success(it) },
                    onFailure = { error ->
                        val message = error.message
                            ?.takeIf { it.isNotBlank() }
                            ?: "Ошибка загрузки. Проверьте интернет."
                        _uiState.value = CompetitionsUiState.Error(message)
                }
            )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.value = CompetitionsUiState.Error(
                    e.message?.takeIf { it.isNotBlank() } ?: "Ошибка загрузки"
                )
        }
    }
}

    override fun onCleared() {
        loadJob?.cancel()
        super.onCleared()
    }
}

