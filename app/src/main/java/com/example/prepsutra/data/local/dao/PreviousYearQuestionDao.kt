package com.example.prepsutra.data.local.dao

import androidx.room.*
import com.example.prepsutra.data.local.entities.PreviousYearQuestionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PreviousYearQuestionDao {
    @Query("SELECT * FROM previous_year_questions ORDER BY year DESC, exam ASC")
    fun getAllPYQs(): Flow<List<PreviousYearQuestionEntity>>

    @Query("SELECT * FROM previous_year_questions WHERE subject = :subject ORDER BY year DESC")
    fun getPYQsBySubject(subject: String): Flow<List<PreviousYearQuestionEntity>>

    @Query("SELECT * FROM previous_year_questions WHERE year = :year ORDER BY exam ASC")
    fun getPYQsByYear(year: Int): Flow<List<PreviousYearQuestionEntity>>

    @Query("SELECT * FROM previous_year_questions WHERE exam = :exam ORDER BY year DESC")
    fun getPYQsByExam(exam: String): Flow<List<PreviousYearQuestionEntity>>

    @Query("SELECT * FROM previous_year_questions WHERE isBookmarked = 1 ORDER BY year DESC")
    fun getBookmarkedPYQs(): Flow<List<PreviousYearQuestionEntity>>

    @Query("SELECT * FROM previous_year_questions WHERE isAttempted = 1 ORDER BY attemptedAt DESC")
    fun getAttemptedPYQs(): Flow<List<PreviousYearQuestionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPYQ(pyq: PreviousYearQuestionEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPYQs(pyqs: List<PreviousYearQuestionEntity>)

    @Update
    suspend fun updatePYQ(pyq: PreviousYearQuestionEntity)

    @Query("UPDATE previous_year_questions SET isBookmarked = :isBookmarked WHERE id = :id")
    suspend fun updateBookmarkStatus(id: String, isBookmarked: Boolean)
}
