package com.example.habittrackingapp.di

import android.content.Context
import androidx.room.Room
import com.example.habittrackingapp.data.local.AppDatabase
import com.example.habittrackingapp.data.local.dao.CompletionDao
import com.example.habittrackingapp.data.local.dao.HabitDao
import com.example.habittrackingapp.data.local.dao.UserDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Hilt module for providing database-related dependencies.
 */
@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "habit_tracker_db"
        ).build()
    }

    @Provides
    fun provideUserDao(db: AppDatabase): UserDao = db.userDao

    @Provides
    fun provideHabitDao(db: AppDatabase): HabitDao = db.habitDao

    @Provides
    fun provideCompletionDao(db: AppDatabase): CompletionDao = db.completionDao
}
