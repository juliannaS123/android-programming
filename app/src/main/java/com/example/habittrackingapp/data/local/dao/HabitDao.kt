package com.example.habittrackingapp.data.local.dao

import androidx.room.*
import com.example.habittrackingapp.data.local.entity.HabitEntity
import kotlinx.coroutines.flow.Flow

/**
 * DAO for [HabitEntity].
 */
@Dao
interface HabitDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHabit(habit: HabitEntity): Long

    @Update
    suspend fun updateHabit(habit: HabitEntity)

    @Delete
    suspend fun deleteHabit(habit: HabitEntity)

    @Query("SELECT * FROM habits WHERE userId = :userId ORDER BY createdAt DESC")
    fun getHabitsForUser(userId: Int): Flow<List<HabitEntity>>

    @Query("SELECT * FROM habits WHERE id = :habitId")
    fun getHabitById(habitId: Int): Flow<HabitEntity?>
}
