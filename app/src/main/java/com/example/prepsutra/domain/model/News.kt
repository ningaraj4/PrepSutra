package com.example.prepsutra.domain.model

import java.util.Date

data class NewsArticle(
    val id: String,
    val title: String,
    val content: String,
    val summary: String,
    val aiSummary: String,
    val category: String,
    val tags: List<String>,
    val source: String,
    val sourceUrl: String,
    val imageUrl: String?,
    val publishedAt: Date,
    val relevanceScore: Float,
    val isBookmarked: Boolean = false,
    val readingTime: Int, // in minutes
    val upscRelevance: UpscRelevance
)

data class UpscRelevance(
    val subjects: List<String>,
    val examRelevance: Float, // 0.0 to 1.0
    val keyPoints: List<String>,
    val relatedTopics: List<String>,
    val previousYearConnections: List<String>
)

data class PreviousYearQuestion(
    val id: String,
    val questionText: String,
    val options: List<String>,
    val correctAnswer: Int,
    val explanation: String,
    val detailedSolution: String,
    val year: Int,
    val exam: String, // UPSC, State PSC, etc.
    val paper: String, // Prelims, Mains, etc.
    val subject: String,
    val topic: String,
    val difficulty: String,
    val marks: Int,
    val timeToSolve: Int, // in seconds
    val isBookmarked: Boolean = false,
    val userAnswer: Int? = null,
    val isAttempted: Boolean = false,
    val isCorrect: Boolean? = null,
    val attemptedAt: Date? = null,
    val tags: List<String>,
    val relatedQuestions: List<String>,
    val conceptsRequired: List<String>
)

data class PYQAnalytics(
    val totalQuestions: Int,
    val attemptedQuestions: Int,
    val correctAnswers: Int,
    val accuracy: Float,
    val subjectWiseAnalysis: Map<String, SubjectAnalysis>,
    val yearWiseAnalysis: Map<Int, YearAnalysis>,
    val difficultyWiseAnalysis: Map<String, DifficultyAnalysis>,
    val topicWiseAnalysis: Map<String, TopicAnalysis>,
    val weakAreas: List<String>,
    val strongAreas: List<String>,
    val recommendedQuestions: List<String>
)

data class SubjectAnalysis(
    val subject: String,
    val totalQuestions: Int,
    val attempted: Int,
    val correct: Int,
    val accuracy: Float,
    val averageTime: Float,
    val trend: String // IMPROVING, DECLINING, STABLE
)

data class YearAnalysis(
    val year: Int,
    val totalQuestions: Int,
    val attempted: Int,
    val correct: Int,
    val accuracy: Float
)

data class DifficultyAnalysis(
    val difficulty: String,
    val totalQuestions: Int,
    val attempted: Int,
    val correct: Int,
    val accuracy: Float,
    val averageTime: Float
)

data class TopicAnalysis(
    val topic: String,
    val totalQuestions: Int,
    val attempted: Int,
    val correct: Int,
    val accuracy: Float,
    val lastAttempted: Date?,
    val needsRevision: Boolean
)
