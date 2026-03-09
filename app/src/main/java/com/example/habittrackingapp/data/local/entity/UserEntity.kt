package com.example.habittrackingapp.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.habittrackingapp.domain.model.User

/**
 * Room entity representing a User.
 */
@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val username: String,
    val passwordHash: String,
    val displayName: String,
    val createdAt: Long
)

fun UserEntity.toDomain(): User = User(
    id = id,
    username = username,
    passwordHash = passwordHash,
    displayName = displayName,
    createdAt = createdAt
)

fun User.toEntity(): UserEntity = UserEntity(
    id = id,
    username = username,
    passwordHash = passwordHash,
    displayName = displayName,
    createdAt = createdAt
)
