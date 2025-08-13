package com.example.prepsutra.data.remote.dto

import com.google.gson.annotations.SerializedName

data class QuestionDto(
    @SerializedName("_id")
    val id: String,
    @SerializedName("categoryId")
    val categoryId: String,
    @SerializedName("questionText")
    val questionText: String,
    @SerializedName("options")
    val options: List<String>,
    @SerializedName("correctAnswer")
    val correctAnswer: Int,
    @SerializedName("explanation")
    val explanation: String?,
    @SerializedName("difficulty")
    val difficulty: String = "MEDIUM",
    @SerializedName("year")
    val year: Int?,
    @SerializedName("tags")
    val tags: List<String> = emptyList(),
    @SerializedName("createdAt")
    val createdAt: String,
    @SerializedName("updatedAt")
    val updatedAt: String
)

data class CategoryDto(
    @SerializedName("_id")
    val id: String,
    @SerializedName("name")
    val name: String,
    @SerializedName("description")
    val description: String,
    @SerializedName("imageUrl")
    val imageUrl: String?,
    @SerializedName("questionCount")
    val questionCount: Int = 0,
    @SerializedName("isActive")
    val isActive: Boolean = true,
    @SerializedName("sortOrder")
    val sortOrder: Int = 0,
    @SerializedName("createdAt")
    val createdAt: String,
    @SerializedName("updatedAt")
    val updatedAt: String
)

data class QuestionsResponse(
    @SerializedName("success")
    val success: Boolean,
    @SerializedName("questions")
    val questions: List<QuestionDto>,
    @SerializedName("total")
    val total: Int,
    @SerializedName("page")
    val page: Int,
    @SerializedName("totalPages")
    val totalPages: Int
)

data class CategoriesResponse(
    @SerializedName("success")
    val success: Boolean,
    @SerializedName("categories")
    val categories: List<CategoryDto>
)

data class SubmitAnswerRequest(
    @SerializedName("questionId")
    val questionId: String,
    @SerializedName("userAnswer")
    val userAnswer: Int,
    @SerializedName("timeSpent")
    val timeSpent: Long
)

data class SubmitAnswerResponse(
    @SerializedName("success")
    val success: Boolean,
    @SerializedName("isCorrect")
    val isCorrect: Boolean,
    @SerializedName("correctAnswer")
    val correctAnswer: Int,
    @SerializedName("explanation")
    val explanation: String?,
    @SerializedName("points")
    val points: Int
)
