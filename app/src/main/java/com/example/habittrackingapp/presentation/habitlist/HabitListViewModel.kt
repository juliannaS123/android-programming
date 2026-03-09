package com.example.habittrackingapp.presentation.habitlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.habittrackingapp.data.local.SessionManager
import com.example.habittrackingapp.domain.model.Habit
import com.example.habittrackingapp.domain.usecase.DeleteHabitUseCase
import com.example.habittrackingapp.domain.usecase.GetHabitsUseCase
import com.example.habittrackingapp.domain.usecase.GetUserCompletionsUseCase
import com.example.habittrackingapp.domain.usecase.SaveHabitUseCase
import com.example.habittrackingapp.domain.usecase.ToggleCompletionUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import javax.inject.Inject

/**
 * ViewModel for the Habit List screen.
 */
@HiltViewModel
class HabitListViewModel @Inject constructor(
    private val getHabitsUseCase: GetHabitsUseCase,
    private val getUserCompletionsUseCase: GetUserCompletionsUseCase,
    private val toggleCompletionUseCase: ToggleCompletionUseCase,
    private val deleteHabitUseCase: DeleteHabitUseCase,
    private val saveHabitUseCase: SaveHabitUseCase,
    private val sessionManager: SessionManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(HabitListUiState())
    val uiState: StateFlow<HabitListUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            sessionManager.userId.collect { userId ->
                if (userId != null) {
                    _uiState.update { it.copy(userId = userId) }
                    loadData(userId)
                }
            }
        }
    }

    private fun loadData(userId: Int) {
        val habitsFlow = getHabitsUseCase(userId)
        val completionsFlow = getUserCompletionsUseCase(userId)
        val today = LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE)

        combine(habitsFlow, completionsFlow) { habits, completions ->
            val completedTodayIds = completions
                .filter { it.completedDate == today }
                .map { it.habitId }
                .toSet()

            HabitListUiState(
                habits = habits,
                completedTodayIds = completedTodayIds,
                isLoading = false,
                userId = userId
            )
        }.onEach { state ->
            _uiState.update { state }
        }.launchIn(viewModelScope)
    }

    fun toggleHabit(habit: Habit) {
        viewModelScope.launch {
            toggleCompletionUseCase(habit)
        }
    }

    fun deleteHabit(habit: Habit) {
        viewModelScope.launch {
            deleteHabitUseCase(habit)
            _uiState.update { it.copy(lastDeletedHabit = habit) }
        }
    }

    fun undoDelete() {
        val lastDeleted = _uiState.value.lastDeletedHabit ?: return
        viewModelScope.launch {
            saveHabitUseCase(lastDeleted)
            _uiState.update { it.copy(lastDeletedHabit = null) }
        }
    }
}

data class HabitListUiState(
    val userId: Int = -1,
    val habits: List<Habit> = emptyList(),
    val completedTodayIds: Set<Int> = emptySet(),
    val isLoading: Boolean = true,
    val lastDeletedHabit: Habit? = null
)
