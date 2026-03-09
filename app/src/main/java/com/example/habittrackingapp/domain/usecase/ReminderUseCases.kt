package com.example.habittrackingapp.domain.usecase

import com.example.habittrackingapp.domain.model.Habit
import com.example.habittrackingapp.domain.repository.HabitRepository
import javax.inject.Inject

/**
 * Use case to toggle habit reminders.
 */
class ToggleReminderUseCase @Inject constructor(
    private val repository: HabitRepository
) {
    suspend operator fun invoke(habit: Habit, enabled: Boolean, time: String? = null) {
        val updatedHabit = habit.copy(reminderEnabled = enabled, reminderTime = time ?: habit.reminderTime)
        repository.updateHabit(updatedHabit)
    }
}
