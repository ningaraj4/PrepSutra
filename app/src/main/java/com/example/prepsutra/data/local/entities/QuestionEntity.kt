package com.example.prepsutra.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.example.prepsutra.data.local.converters.ListConverter

@Entity(tableName = "questions")
@TypeConverters(ListConverter::class)
data class QuestionEntity(
    @PrimaryKey
    val id: String,
    val categoryId: String,
    val questionText: String,
    val options: List<String>,
    val correctAnswer: Int, // Index of correct option
    val explanation: String? = null,
    val difficulty: String = "MEDIUM", // EASY, MEDIUM, HARD
    val year: Int? = null, // For PYQ
    val isBookmarked: Boolean = false,
    val isAttempted: Boolean = false,
    val userAnswer: Int? = null,
    val isCorrect: Boolean? = null,
    val timeSpent: Long = 0L, // in milliseconds
    val tags: List<String> = emptyList(),
    val lastUpdated: Long = System.currentTimeMillis(),
    val createdAt: Long = System.currentTimeMillis()
)
