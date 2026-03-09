package com.example.habittrackingapp.data.repository

import com.example.habittrackingapp.data.local.dao.UserDao
import com.example.habittrackingapp.data.local.entity.toDomain
import com.example.habittrackingapp.data.local.entity.toEntity
import com.example.habittrackingapp.domain.model.User
import com.example.habittrackingapp.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

/**
 * Implementation of [UserRepository] using Room.
 */
class UserRepositoryImpl @Inject constructor(
    private val userDao: UserDao
) : UserRepository {
    override suspend fun createUser(user: User): Long {
        return userDao.insertUser(user.toEntity())
    }

    override suspend fun getUserByUsername(username: String): User? {
        return userDao.getUserByUsername(username)?.toDomain()
    }

    override suspend fun getUserById(userId: Int): Flow<User?> {
        return userDao.getUserById(userId).map { it?.toDomain() }
    }

    override suspend fun updateUser(user: User) {
        userDao.updateUser(user.toEntity())
    }

    override suspend fun deleteUser(user: User) {
        userDao.deleteUser(user.toEntity())
    }
}
