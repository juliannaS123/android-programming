package com.example.habittrackingapp.domain.usecase

import com.example.habittrackingapp.domain.model.Completion
import com.example.habittrackingapp.domain.repository.HabitRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * Use case to get all completions for a user.
 */
class GetUserCompletionsUseCase @Inject constructor(
    private val repository: HabitRepository
) {
    operator fun invoke(userId: Int): Flow<List<Completion>> = repository.getCompletionsForUser(userId)
}

/**
 * Use case to get all completions for a specific habit.
 */
class GetHabitCompletionsUseCase @Inject constructor(
    private val repository: HabitRepository
) {
    operator fun invoke(habitId: Int): Flow<List<Completion>> = repository.getCompletionsForHabit(habitId)
}
