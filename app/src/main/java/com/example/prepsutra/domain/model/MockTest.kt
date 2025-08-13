package com.example.prepsutra.domain.model

import java.util.Date

data class MockTest(
    val id: String,
    val title: String,
    val description: String,
    val categoryId: String,
    val categoryName: String,
    val questions: List<Question>,
    val duration: Int, // in minutes
    val totalMarks: Int,
    val difficulty: String,
    val instructions: List<String>,
    val isAttempted: Boolean = false,
    val bestScore: Int? = null,
    val attemptsCount: Int = 0,
    val createdAt: Date,
    val updatedAt: Date
)

data class MockTestAttempt(
    val id: String,
    val mockTestId: String,
    val userId: String,
    val answers: Map<String, Int>, // questionId to selectedOption
    val score: Int,
    val totalQuestions: Int,
    val correctAnswers: Int,
    val timeSpent: Int, // in seconds
    val startTime: Date,
    val endTime: Date,
    val isCompleted: Boolean,
    val analytics: MockTestAnalytics
)

data class MockTestAnalytics(
    val categoryWiseScore: Map<String, CategoryScore>,
    val difficultyWiseScore: Map<String, DifficultyScore>,
    val timeAnalysis: TimeAnalysis,
    val accuracy: Float,
    val rank: Int? = null,
    val percentile: Float? = null
)

data class CategoryScore(
    val categoryName: String,
    val totalQuestions: Int,
    val correctAnswers: Int,
    val accuracy: Float,
    val timeSpent: Int
)

data class DifficultyScore(
    val difficulty: String,
    val totalQuestions: Int,
    val correctAnswers: Int,
    val accuracy: Float
)

data class TimeAnalysis(
    val totalTime: Int,
    val averageTimePerQuestion: Float,
    val fastestQuestion: Int,
    val slowestQuestion: Int,
    val timeDistribution: List<Int> // time spent on each question
)
