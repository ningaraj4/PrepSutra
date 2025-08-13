package com.example.prepsutra.data.mappers

import com.example.prepsutra.data.local.entities.NewsArticleEntity
import com.example.prepsutra.data.local.entities.QuestionEntity
import com.example.prepsutra.data.local.entities.StudyPlanEntity
import com.example.prepsutra.data.local.entities.UserEntity
import com.example.prepsutra.data.remote.dto.NewsArticleDto
import com.example.prepsutra.data.remote.dto.QuestionDto
import com.example.prepsutra.data.remote.dto.UserDto
import com.example.prepsutra.domain.model.Category
import com.example.prepsutra.domain.model.NewsArticle
import com.example.prepsutra.domain.model.Question
import com.example.prepsutra.domain.model.StudyPlan
import com.example.prepsutra.domain.model.User
import java.text.SimpleDateFormat
import java.util.*

// DTO to Entity mappers
fun UserDto.toEntity(token: String? = null): UserEntity {
    return UserEntity(
        id = id,
        name = name,
        email = email,
        profileImage = profileImage,
        totalQuestions = totalQuestions,
        correctAnswers = correctAnswers,
        streak = streak,
        points = points,
        token = token,
        isLoggedIn = true,
        lastSyncTime = System.currentTimeMillis(),
        createdAt = parseDate(createdAt),
        updatedAt = parseDate(updatedAt)
    )
}

// Removed CategoryDto.toEntity() as it's not needed in the current implementation

fun QuestionDto.toEntity(): QuestionEntity {
    return QuestionEntity(
        id = id,
        categoryId = categoryId,
        questionText = questionText,
        options = options,
        correctAnswer = correctAnswer,
        explanation = explanation,
        difficulty = difficulty,
        year = year,
        tags = tags,
        lastUpdated = parseDate(updatedAt),
        createdAt = parseDate(createdAt)
    )
}

fun NewsArticleDto.toEntity(): NewsArticleEntity {
    return NewsArticleEntity(
        id = id,
        title = title,
        content = content,
        summary = summary,
        imageUrl = imageUrl,
        sourceUrl = sourceUrl,
        source = source,
        category = category,
        tags = tags,
        publishedAt = parseDate(publishedAt),
        createdAt = parseDate(createdAt),
        lastUpdated = parseDate(updatedAt)
    )
}

// Entity to Domain model mappers
fun UserEntity.toDomain(): User {
    return User(
        id = id,
        name = name,
        email = email,
        profileImage = profileImage,
        totalQuestions = totalQuestions,
        correctAnswers = correctAnswers,
        streak = streak,
        points = points,
        accuracy = if (totalQuestions > 0) (correctAnswers.toFloat() / totalQuestions * 100).toInt() else 0,
        isLoggedIn = isLoggedIn,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}

// Removed CategoryEntity.toDomain() as it's not needed in the current implementation

fun QuestionEntity.toDomain(): Question {
    return Question(
        id = id,
        categoryId = categoryId,
        questionText = questionText,
        options = options,
        correctAnswer = correctAnswer,
        explanation = explanation,
        difficulty = difficulty,
        year = year,
        isBookmarked = isBookmarked,
        isAttempted = isAttempted,
        userAnswer = userAnswer,
        isCorrect = isCorrect,
        timeSpent = timeSpent,
        tags = tags
    )
}

fun NewsArticleEntity.toDomain(): NewsArticle {
    return NewsArticle(
        id = id,
        title = title,
        content = content,
        summary = summary,
        imageUrl = imageUrl,
        sourceUrl = sourceUrl,
        source = source,
        category = category,
        tags = tags,
        isBookmarked = isBookmarked,
        isRead = isRead,
        publishedAt = publishedAt
    )
}

fun StudyPlanEntity.toDomain(): StudyPlan {
    return StudyPlan(
        id = id,
        userId = userId,
        title = title,
        description = description,
        targetExamDate = targetDate,
        dailyStudyHours = dailyGoal.toInt(),
        progress = if (totalQuestions > 0) currentProgress.toFloat() / totalQuestions else 0f,
        isActive = isActive,
        subjects = emptyList(),
        goals = emptyList(),
        totalQuestions = totalQuestions,
        currentProgress = currentProgress,
        isCompleted = isCompleted,
        createdAt = Date(createdAt),
        updatedAt = Date(updatedAt)
    )
}

// Helper function to parse date strings
private fun parseDate(dateString: String): Long {
    return try {
        val format = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault())
        format.timeZone = TimeZone.getTimeZone("UTC")
        format.parse(dateString)?.time ?: System.currentTimeMillis()
    } catch (e: Exception) {
        System.currentTimeMillis()
    }
}
