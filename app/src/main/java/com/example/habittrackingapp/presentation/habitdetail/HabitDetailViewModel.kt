package com.example.habittrackingapp.presentation.habitdetail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.habittrackingapp.domain.model.Completion
import com.example.habittrackingapp.domain.model.Habit
import com.example.habittrackingapp.domain.usecase.GetHabitCompletionsUseCase
import com.example.habittrackingapp.domain.usecase.GetHabitUseCase
import com.example.habittrackingapp.domain.usecase.ToggleCompletionUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for the Habit Detail screen.
 */
@HiltViewModel
class HabitDetailViewModel @Inject constructor(
    private val getHabitUseCase: GetHabitUseCase,
    private val getHabitCompletionsUseCase: GetHabitCompletionsUseCase,
    private val toggleCompletionUseCase: ToggleCompletionUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val habitId: Int = checkNotNull(savedStateHandle["habitId"])

    private val _uiState = MutableStateFlow(HabitDetailUiState())
    val uiState: StateFlow<HabitDetailUiState> = _uiState.asStateFlow()

    init {
        loadHabit()
    }

    private fun loadHabit() {
        viewModelScope.launch {
            getHabitUseCase(habitId).collect { habit ->
                _uiState.update { it.copy(habit = habit) }
            }
        }
        viewModelScope.launch {
            getHabitCompletionsUseCase(habitId).collect { completions ->
                _uiState.update { it.copy(completions = completions) }
            }
        }
    }

    fun toggleCompletion() {
        val habit = _uiState.value.habit ?: return
        viewModelScope.launch {
            toggleCompletionUseCase(habit)
        }
    }
}

data class HabitDetailUiState(
    val habit: Habit? = null,
    val completions: List<Completion> = emptyList()
)
