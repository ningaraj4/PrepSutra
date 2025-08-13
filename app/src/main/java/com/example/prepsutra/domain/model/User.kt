package com.example.prepsutra.domain.model

data class User(
    val id: String,
    val name: String,
    val email: String,
    val profileImage: String? = null,
    val totalQuestions: Int = 0,
    val correctAnswers: Int = 0,
    val streak: Int = 0,
    val points: Int = 0,
    val accuracy: Int = 0,
    val isLoggedIn: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)
