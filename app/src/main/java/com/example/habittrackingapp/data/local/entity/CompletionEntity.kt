package com.example.habittrackingapp.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import com.example.habittrackingapp.domain.model.Completion

/**
 * Room entity representing a Habit Completion.
 */
@Entity(
    tableName = "completions",
    foreignKeys = [
        ForeignKey(
            entity = HabitEntity::class,
            parentColumns = ["id"],
            childColumns = ["habitId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = UserEntity::class,
            parentColumns = ["id"],
            childColumns = ["userId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class CompletionEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val habitId: Int,
    val userId: Int,
    val completedDate: String
)

fun CompletionEntity.toDomain(): Completion = Completion(
    id = id,
    habitId = habitId,
    userId = userId,
    completedDate = completedDate
)

fun Completion.toEntity(): CompletionEntity = CompletionEntity(
    id = id,
    habitId = habitId,
    userId = userId,
    completedDate = completedDate
)
