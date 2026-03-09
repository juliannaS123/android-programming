package com.example.habittrackingapp.domain.usecase

import com.example.habittrackingapp.domain.model.User
import com.example.habittrackingapp.domain.repository.UserRepository
import org.mindrot.jbcrypt.BCrypt
import javax.inject.Inject

/**
 * Use case for registering a new user.
 */
class RegisterUseCase @Inject constructor(
    private val userRepository: UserRepository
) {
    suspend operator fun invoke(username: String, password: String, displayName: String): Result<Long> {
        if (username.isBlank() || password.isBlank()) {
            return Result.failure(Exception("Username and password cannot be empty"))
        }
        val existingUser = userRepository.getUserByUsername(username)
        if (existingUser != null) {
            return Result.failure(Exception("Username already exists"))
        }
        val passwordHash = BCrypt.hashpw(password, BCrypt.gensalt())
        val user = User(
            username = username,
            passwordHash = passwordHash,
            displayName = displayName
        )
        return try {
            val id = userRepository.createUser(user)
            Result.success(id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

/**
 * Use case for logging in a user.
 */
class LoginUseCase @Inject constructor(
    private val userRepository: UserRepository
) {
    suspend operator fun invoke(username: String, password: String): Result<User> {
        val user = userRepository.getUserByUsername(username)
            ?: return Result.failure(Exception("Invalid username or password"))
        
        return if (BCrypt.checkpw(password, user.passwordHash)) {
            Result.success(user)
        } else {
            Result.failure(Exception("Invalid username or password"))
        }
    }
}
