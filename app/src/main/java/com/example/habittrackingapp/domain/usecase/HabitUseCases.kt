package com.example.habittrackingapp.domain.usecase

import com.example.habittrackingapp.domain.model.Completion
import com.example.habittrackingapp.domain.model.Habit
import com.example.habittrackingapp.domain.repository.HabitRepository
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import javax.inject.Inject

/**
 * Use case to get all habits for a user.
 */
class GetHabitsUseCase @Inject constructor(
    private val repository: HabitRepository
) {
    operator fun invoke(userId: Int): Flow<List<Habit>> = repository.getHabitsForUser(userId)
}

/**
 * Use case to get a single habit by ID.
 */
class GetHabitUseCase @Inject constructor(
    private val repository: HabitRepository
) {
    operator fun invoke(habitId: Int): Flow<Habit?> = repository.getHabitById(habitId)
}

/**
 * Use case to add or update a habit.
 */
class SaveHabitUseCase @Inject constructor(
    private val repository: HabitRepository
) {
    suspend operator fun invoke(habit: Habit) {
        if (habit.id == 0) {
            repository.insertHabit(habit)
        } else {
            repository.updateHabit(habit)
        }
    }
}

/**
 * Use case to delete a habit.
 */
class DeleteHabitUseCase @Inject constructor(
    private val repository: HabitRepository
) {
    suspend operator fun invoke(habit: Habit) = repository.deleteHabit(habit)
}
