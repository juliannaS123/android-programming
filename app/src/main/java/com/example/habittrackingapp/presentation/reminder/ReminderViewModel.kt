package com.example.habittrackingapp.presentation.reminder

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.habittrackingapp.data.local.SessionManager
import com.example.habittrackingapp.domain.model.Habit
import com.example.habittrackingapp.domain.usecase.GetHabitsUseCase
import com.example.habittrackingapp.domain.usecase.ToggleReminderUseCase
import com.example.habittrackingapp.service.ReminderManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for the Reminder Setup screen.
 */
@HiltViewModel
class ReminderViewModel @Inject constructor(
    private val getHabitsUseCase: GetHabitsUseCase,
    private val toggleReminderUseCase: ToggleReminderUseCase,
    private val sessionManager: SessionManager,
    private val reminderManager: ReminderManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(ReminderUiState())
    val uiState: StateFlow<ReminderUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            sessionManager.userId.collect { userId ->
                if (userId != null) {
                    loadHabits(userId)
                }
            }
        }
    }

    private fun loadHabits(userId: Int) {
        viewModelScope.launch {
            getHabitsUseCase(userId).collect { habits ->
                _uiState.update { it.copy(habits = habits) }
            }
        }
    }

    fun toggleReminder(habit: Habit, enabled: Boolean, time: String? = null) {
        viewModelScope.launch {
            toggleReminderUseCase(habit, enabled, time)
            val updatedHabit = habit.copy(reminderEnabled = enabled, reminderTime = time ?: habit.reminderTime)
            if (enabled) {
                reminderManager.scheduleReminder(updatedHabit)
            } else {
                reminderManager.cancelReminder(habit.id)
            }
        }
    }
}

data class ReminderUiState(
    val habits: List<Habit> = emptyList()
)
