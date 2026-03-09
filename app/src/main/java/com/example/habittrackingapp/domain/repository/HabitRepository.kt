package com.example.habittrackingapp.domain.repository

import com.example.habittrackingapp.domain.model.Completion
import com.example.habittrackingapp.domain.model.Habit
import kotlinx.coroutines.flow.Flow

/**
 * Interface for Habit and Completion operations.
 */
interface HabitRepository {
    // Habits
    suspend fun insertHabit(habit: Habit): Long
    suspend fun updateHabit(habit: Habit)
    suspend fun deleteHabit(habit: Habit)
    fun getHabitsForUser(userId: Int): Flow<List<Habit>>
    fun getHabitById(habitId: Int): Flow<Habit?>

    // Completions
    suspend fun insertCompletion(completion: Completion): Long
    suspend fun deleteCompletion(completion: Completion)
    fun getCompletionsForHabit(habitId: Int): Flow<List<Completion>>
    fun getCompletionsForUser(userId: Int): Flow<List<Completion>>
    suspend fun getCompletionForDate(habitId: Int, date: String): Completion?
}
