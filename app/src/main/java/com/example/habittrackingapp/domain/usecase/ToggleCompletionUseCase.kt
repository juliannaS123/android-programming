package com.example.habittrackingapp.domain.usecase

import com.example.habittrackingapp.domain.model.Completion
import com.example.habittrackingapp.domain.model.Habit
import com.example.habittrackingapp.domain.repository.HabitRepository
import com.example.habittrackingapp.domain.util.StreakCalculator
import kotlinx.coroutines.flow.first
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import javax.inject.Inject

/**
 * Use case to toggle habit completion for today and update streaks.
 */
class ToggleCompletionUseCase @Inject constructor(
    private val repository: HabitRepository
) {
    private val dateFormatter = DateTimeFormatter.ISO_LOCAL_DATE

    /**
     * Toggles completion for a habit on a specific date.
     * Updates the habit's currentStreak, longestStreak, and totalCompletions.
     */
    suspend operator fun invoke(habit: Habit, date: LocalDate = LocalDate.now()): Result<Unit> {
        val dateString = date.format(dateFormatter)
        
        return try {
            val existing = repository.getCompletionForDate(habit.id, dateString)
            if (existing != null) {
                repository.deleteCompletion(existing)
            } else {
                repository.insertCompletion(
                    Completion(habitId = habit.id, userId = habit.userId, completedDate = dateString)
                )
            }
            
            // Recalculate stats
            val completions = repository.getCompletionsForHabit(habit.id).first()
            val dateStrings = completions.map { it.completedDate }
            val (current, longest) = StreakCalculator.calculateStreaks(dateStrings)
            
            val updatedHabit = habit.copy(
                currentStreak = current,
                longestStreak = longest,
                totalCompletions = completions.size
            )
            repository.updateHabit(updatedHabit)
            
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
