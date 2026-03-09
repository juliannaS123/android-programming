package com.example.habittrackingapp.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import com.example.habittrackingapp.domain.model.Habit

/**
 * Room entity representing a Habit.
 */
@Entity(
    tableName = "habits",
    foreignKeys = [
        ForeignKey(
            entity = UserEntity::class,
            parentColumns = ["id"],
            childColumns = ["userId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class HabitEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val userId: Int,
    val name: String,
    val description: String,
    val category: String,
    val colorCode: String,
    val frequency: String,
    val createdAt: Long,
    val currentStreak: Int,
    val longestStreak: Int,
    val totalCompletions: Int,
    val reminderEnabled: Boolean,
    val reminderTime: String?
)

fun HabitEntity.toDomain(): Habit = Habit(
    id = id,
    userId = userId,
    name = name,
    description = description,
    category = category,
    colorCode = colorCode,
    frequency = frequency,
    createdAt = createdAt,
    currentStreak = currentStreak,
    longestStreak = longestStreak,
    totalCompletions = totalCompletions,
    reminderEnabled = reminderEnabled,
    reminderTime = reminderTime
)

fun Habit.toEntity(): HabitEntity = HabitEntity(
    id = id,
    userId = userId,
    name = name,
    description = description,
    category = category,
    colorCode = colorCode,
    frequency = frequency,
    createdAt = createdAt,
    currentStreak = currentStreak,
    longestStreak = longestStreak,
    totalCompletions = totalCompletions,
    reminderEnabled = reminderEnabled,
    reminderTime = reminderTime
)
