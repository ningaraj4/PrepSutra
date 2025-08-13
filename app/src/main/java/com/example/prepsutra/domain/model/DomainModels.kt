package com.example.prepsutra.domain.model

data class Category(
    val id: String,
    val name: String,
    val description: String,
    val imageUrl: String? = null,
    val questionCount: Int = 0,
    val isActive: Boolean = true,
    val sortOrder: Int = 0
)

data class Question(
    val id: String,
    val categoryId: String,
    val questionText: String,
    val options: List<String>,
    val correctAnswer: Int,
    val explanation: String? = null,
    val difficulty: String = "MEDIUM",
    val year: Int? = null,
    val isBookmarked: Boolean = false,
    val isAttempted: Boolean = false,
    val userAnswer: Int? = null,
    val isCorrect: Boolean? = null,
    val timeSpent: Long = 0L,
    val tags: List<String> = emptyList()
)

// NewsArticle class moved to News.kt

// StudyPlan class moved to StudyPlan.kt

data class LeaderboardUser(
    val userId: String,
    val name: String,
    val profileImage: String?,
    val points: Int,
    val rank: Int
)

data class QuizSession(
    val id: String,
    val categoryId: String,
    val questions: List<Question>,
    val currentQuestionIndex: Int = 0,
    val score: Int = 0,
    val startTime: Long = System.currentTimeMillis(),
    val endTime: Long? = null,
    val isCompleted: Boolean = false
)

sealed class Resource<T>(
    val data: T? = null,
    val message: String? = null
) {
    class Success<T>(data: T) : Resource<T>(data)
    class Error<T>(message: String, data: T? = null) : Resource<T>(data, message)
    class Loading<T>(data: T? = null) : Resource<T>(data)
}
