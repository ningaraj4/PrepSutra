package com.example.prepsutra.data.local.dao

import androidx.room.*
import com.example.prepsutra.data.local.entities.QuestionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface QuestionDao {
    
    @Query("SELECT * FROM questions WHERE categoryId = :categoryId ORDER BY createdAt DESC")
    fun getQuestionsByCategory(categoryId: String): Flow<List<QuestionEntity>>
    
    @Query("SELECT * FROM questions WHERE isBookmarked = 1 ORDER BY lastUpdated DESC")
    fun getBookmarkedQuestions(): Flow<List<QuestionEntity>>
    
    @Query("SELECT * FROM questions WHERE isAttempted = 1 ORDER BY lastUpdated DESC")
    fun getAttemptedQuestions(): Flow<List<QuestionEntity>>
    
    @Query("SELECT * FROM questions WHERE isAttempted = 1 AND isCorrect = 0 ORDER BY lastUpdated DESC")
    fun getIncorrectQuestions(): Flow<List<QuestionEntity>>
    
    @Query("SELECT * FROM questions WHERE year IS NOT NULL ORDER BY year DESC")
    fun getPYQQuestions(): Flow<List<QuestionEntity>>
    
    @Query("SELECT * FROM questions WHERE questionText LIKE '%' || :searchQuery || '%' OR explanation LIKE '%' || :searchQuery || '%'")
    fun searchQuestions(searchQuery: String): Flow<List<QuestionEntity>>
    
    @Query("SELECT * FROM questions WHERE id = :questionId")
    suspend fun getQuestionById(questionId: String): QuestionEntity?
    
    @Query("SELECT * FROM questions WHERE categoryId = :categoryId AND isAttempted = 0 ORDER BY RANDOM() LIMIT :limit")
    suspend fun getRandomUnattemptedQuestions(categoryId: String, limit: Int): List<QuestionEntity>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuestion(question: QuestionEntity)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuestions(questions: List<QuestionEntity>)
    
    @Update
    suspend fun updateQuestion(question: QuestionEntity)
    
    @Query("UPDATE questions SET isBookmarked = :isBookmarked WHERE id = :questionId")
    suspend fun updateBookmarkStatus(questionId: String, isBookmarked: Boolean)
    
    @Query("UPDATE questions SET isAttempted = 1, userAnswer = :userAnswer, isCorrect = :isCorrect, timeSpent = :timeSpent WHERE id = :questionId")
    suspend fun updateQuestionAttempt(questionId: String, userAnswer: Int, isCorrect: Boolean, timeSpent: Long)
    
    @Query("SELECT COUNT(*) FROM questions WHERE categoryId = :categoryId")
    suspend fun getQuestionCountByCategory(categoryId: String): Int
    
    @Query("SELECT COUNT(*) FROM questions WHERE categoryId = :categoryId AND isAttempted = 1")
    suspend fun getAttemptedCountByCategory(categoryId: String): Int
    
    @Query("SELECT COUNT(*) FROM questions WHERE categoryId = :categoryId AND isAttempted = 1 AND isCorrect = 1")
    suspend fun getCorrectCountByCategory(categoryId: String): Int
    
    @Query("DELETE FROM questions WHERE id = :questionId")
    suspend fun deleteQuestion(questionId: String)
    
    @Query("DELETE FROM questions WHERE categoryId = :categoryId")
    suspend fun deleteQuestionsByCategory(categoryId: String)
    
    @Query("DELETE FROM questions")
    suspend fun deleteAllQuestions()
}
