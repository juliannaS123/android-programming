package com.example.habittrackingapp.domain.model

/**
 * Domain model representing a User.
 */
data class User(
    val id: Int = 0,
    val username: String,
    val passwordHash: String,
    val displayName: String,
    val createdAt: Long = System.currentTimeMillis()
)
