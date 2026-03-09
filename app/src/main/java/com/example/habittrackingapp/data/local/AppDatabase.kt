package com.example.habittrackingapp.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.habittrackingapp.data.local.dao.CompletionDao
import com.example.habittrackingapp.data.local.dao.HabitDao
import com.example.habittrackingapp.data.local.dao.UserDao
import com.example.habittrackingapp.data.local.entity.CompletionEntity
import com.example.habittrackingapp.data.local.entity.HabitEntity
import com.example.habittrackingapp.data.local.entity.UserEntity

/**
 * Room database for the Habit Tracker application.
 */
@Database(
    entities = [UserEntity::class, HabitEntity::class, CompletionEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract val userDao: UserDao
    abstract val habitDao: HabitDao
    abstract val completionDao: CompletionDao
}
