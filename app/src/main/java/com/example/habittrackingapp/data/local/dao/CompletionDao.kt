package com.example.habittrackingapp.data.local.dao

import androidx.room.*
import com.example.habittrackingapp.data.local.entity.CompletionEntity
import kotlinx.coroutines.flow.Flow

/**
 * DAO for [CompletionEntity].
 */
@Dao
interface CompletionDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertCompletion(completion: CompletionEntity): Long

    @Delete
    suspend fun deleteCompletion(completion: CompletionEntity)

    @Query("SELECT * FROM completions WHERE habitId = :habitId")
    fun getCompletionsForHabit(habitId: Int): Flow<List<CompletionEntity>>

    @Query("SELECT * FROM completions WHERE userId = :userId")
    fun getCompletionsForUser(userId: Int): Flow<List<CompletionEntity>>

    @Query("SELECT * FROM completions WHERE habitId = :habitId AND completedDate = :date LIMIT 1")
    suspend fun getCompletionForDate(habitId: Int, date: String): CompletionEntity?
}
