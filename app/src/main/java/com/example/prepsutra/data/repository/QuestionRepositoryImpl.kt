package com.example.prepsutra.data.repository

import com.example.prepsutra.data.local.dao.QuestionDao
import com.example.prepsutra.data.mappers.toDomain
import com.example.prepsutra.data.mappers.toEntity
import com.example.prepsutra.data.remote.api.PrepSutraApiService
import com.example.prepsutra.data.remote.dto.SubmitAnswerRequest
import com.example.prepsutra.domain.model.Question
import com.example.prepsutra.domain.model.Resource
import com.example.prepsutra.domain.repository.QuestionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class QuestionRepositoryImpl @Inject constructor(
    private val apiService: PrepSutraApiService,
    private val questionDao: QuestionDao
) : QuestionRepository {

    override fun getQuestionsByCategory(categoryId: String): Flow<List<Question>> {
        return questionDao.getQuestionsByCategory(categoryId).map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun getBookmarkedQuestions(): Flow<List<Question>> {
        return questionDao.getBookmarkedQuestions().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun getAttemptedQuestions(): Flow<List<Question>> {
        return questionDao.getAttemptedQuestions().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun searchQuestions(query: String): Flow<List<Question>> {
        return questionDao.searchQuestions(query).map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun getRandomQuestions(categoryId: String, limit: Int): Resource<List<Question>> {
        return try {
            // Try to get from API first
            val response = apiService.getRandomQuestions(categoryId, limit)
            if (response.isSuccessful && response.body()?.success == true) {
                val questions = response.body()!!.questions.map { it.toEntity() }
                
                // Cache in local database
                questionDao.insertQuestions(questions)
                
                Resource.Success(questions.map { it.toDomain() })
            } else {
                // Fallback to local database
                val localQuestions = questionDao.getRandomUnattemptedQuestions(categoryId, limit)
                Resource.Success(localQuestions.map { it.toDomain() })
            }
        } catch (e: Exception) {
            // Fallback to local database on network error
            try {
                val localQuestions = questionDao.getRandomUnattemptedQuestions(categoryId, limit)
                Resource.Success(localQuestions.map { it.toDomain() })
            } catch (localError: Exception) {
                Resource.Error(e.message ?: "Failed to load questions")
            }
        }
    }

    override suspend fun submitAnswer(questionId: String, userAnswer: Int, timeSpent: Long): Resource<Boolean> {
        return try {
            // Get question to check correct answer
            val question = questionDao.getQuestionById(questionId)
            if (question != null) {
                val isCorrect = question.correctAnswer == userAnswer
                
                // Update local database
                questionDao.updateQuestionAttempt(questionId, userAnswer, isCorrect, timeSpent)
                
                // Try to submit to API
                try {
                    val response = apiService.submitAnswer(
                        SubmitAnswerRequest(questionId, userAnswer, timeSpent)
                    )
                    if (response.isSuccessful) {
                        Resource.Success(isCorrect)
                    } else {
                        Resource.Success(isCorrect) // Local update succeeded
                    }
                } catch (apiError: Exception) {
                    Resource.Success(isCorrect) // Local update succeeded, API failed
                }
            } else {
                Resource.Error("Question not found")
            }
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed to submit answer")
        }
    }

    override suspend fun toggleBookmark(questionId: String): Resource<Unit> {
        return try {
            val question = questionDao.getQuestionById(questionId)
            if (question != null) {
                questionDao.updateBookmarkStatus(questionId, !question.isBookmarked)
                Resource.Success(Unit)
            } else {
                Resource.Error("Question not found")
            }
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed to toggle bookmark")
        }
    }

    override suspend fun syncQuestions(): Resource<Unit> {
        return try {
            val response = apiService.getQuestions()
            if (response.isSuccessful && response.body()?.success == true) {
                val questions = response.body()!!.questions.map { it.toEntity() }
                questionDao.insertQuestions(questions)
                Resource.Success(Unit)
            } else {
                Resource.Error("Failed to sync questions")
            }
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Network error during sync")
        }
    }
}
