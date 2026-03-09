package com.example.habittrackingapp.domain.model

/**
 * Domain model representing a Habit.
 */
data class Habit(
    val id: Int = 0,
    val userId: Int,
    val name: String,
    val description: String,
    val category: String,
    val colorCode: String,
    val frequency: String, // "daily" or "weekly"
    val createdAt: Long = System.currentTimeMillis(),
    val currentStreak: Int = 0,
    val longestStreak: Int = 0,
    val totalCompletions: Int = 0,
    val reminderEnabled: Boolean = false,
    val reminderTime: String? = null // HH:mm
)
