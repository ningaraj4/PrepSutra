package com.example.prepsutra.domain.repository

import com.example.prepsutra.domain.model.*
import kotlinx.coroutines.flow.Flow

interface QuestionRepository {
    fun getQuestionsByCategory(categoryId: String): Flow<List<Question>>
    fun getBookmarkedQuestions(): Flow<List<Question>>
    fun getAttemptedQuestions(): Flow<List<Question>>
    fun searchQuestions(query: String): Flow<List<Question>>
    suspend fun getRandomQuestions(categoryId: String, limit: Int): Resource<List<Question>>
    suspend fun submitAnswer(questionId: String, userAnswer: Int, timeSpent: Long): Resource<Boolean>
    suspend fun toggleBookmark(questionId: String): Resource<Unit>
    suspend fun syncQuestions(): Resource<Unit>
}

interface CategoryRepository {
    fun getAllCategories(): Flow<List<Category>>
    fun searchCategories(query: String): Flow<List<Category>>
    suspend fun syncCategories(): Resource<Unit>
}
