package com.example.habittrackingapp.data.repository

import com.example.habittrackingapp.data.local.dao.CompletionDao
import com.example.habittrackingapp.data.local.dao.HabitDao
import com.example.habittrackingapp.data.local.entity.toDomain
import com.example.habittrackingapp.data.local.entity.toEntity
import com.example.habittrackingapp.domain.model.Completion
import com.example.habittrackingapp.domain.model.Habit
import com.example.habittrackingapp.domain.repository.HabitRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

/**
 * Implementation of [HabitRepository] using Room.
 */
class HabitRepositoryImpl @Inject constructor(
    private val habitDao: HabitDao,
    private val completionDao: CompletionDao
) : HabitRepository {
    override suspend fun insertHabit(habit: Habit): Long {
        return habitDao.insertHabit(habit.toEntity())
    }

    override suspend fun updateHabit(habit: Habit) {
        habitDao.updateHabit(habit.toEntity())
    }

    override suspend fun deleteHabit(habit: Habit) {
        habitDao.deleteHabit(habit.toEntity())
    }

    override fun getHabitsForUser(userId: Int): Flow<List<Habit>> {
        return habitDao.getHabitsForUser(userId).map { list -> list.map { it.toDomain() } }
    }

    override fun getHabitById(habitId: Int): Flow<Habit?> {
        return habitDao.getHabitById(habitId).map { it?.toDomain() }
    }

    override suspend fun insertCompletion(completion: Completion): Long {
        return completionDao.insertCompletion(completion.toEntity())
    }

    override suspend fun deleteCompletion(completion: Completion) {
        completionDao.deleteCompletion(completion.toEntity())
    }

    override fun getCompletionsForHabit(habitId: Int): Flow<List<Completion>> {
        return completionDao.getCompletionsForHabit(habitId).map { list -> list.map { it.toDomain() } }
    }

    override fun getCompletionsForUser(userId: Int): Flow<List<Completion>> {
        return completionDao.getCompletionsForUser(userId).map { list -> list.map { it.toDomain() } }
    }

    override suspend fun getCompletionForDate(habitId: Int, date: String): Completion? {
        return completionDao.getCompletionForDate(habitId, date)?.toDomain()
    }
}
