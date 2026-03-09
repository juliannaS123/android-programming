package com.example.habittrackingapp.domain.repository

import com.example.habittrackingapp.domain.model.User
import kotlinx.coroutines.flow.Flow

/**
 * Interface for User operations.
 */
interface UserRepository {
    suspend fun createUser(user: User): Long
    suspend fun getUserByUsername(username: String): User?
    suspend fun getUserById(userId: Int): Flow<User?>
    suspend fun updateUser(user: User)
    suspend fun deleteUser(user: User)
}
