package com.example.habittrackingapp.domain.model

/**
 * Domain model representing a Habit Completion.
 */
data class Completion(
    val id: Int = 0,
    val habitId: Int,
    val userId: Int,
    val completedDate: String // yyyy-MM-dd
)
