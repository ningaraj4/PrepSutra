package com.example.prepsutra.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey
    val id: String,
    val name: String,
    val email: String,
    val profileImage: String? = null,
    val totalQuestions: Int = 0,
    val correctAnswers: Int = 0,
    val streak: Int = 0,
    val points: Int = 0,
    val token: String? = null,
    val isLoggedIn: Boolean = false,
    val lastSyncTime: Long = 0L,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)
