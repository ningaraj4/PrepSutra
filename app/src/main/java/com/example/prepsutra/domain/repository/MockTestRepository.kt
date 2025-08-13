package com.example.prepsutra.domain.repository

import com.example.prepsutra.domain.model.MockTest
import com.example.prepsutra.domain.model.MockTestAttempt
import com.example.prepsutra.domain.model.Resource
import kotlinx.coroutines.flow.Flow

interface MockTestRepository {
    fun getAllMockTests(): Flow<List<MockTest>>
    fun getMockTestsByCategory(categoryId: String): Flow<List<MockTest>>
    suspend fun getMockTestById(id: String): MockTest?
    suspend fun startMockTest(mockTestId: String): Resource<MockTestAttempt>
    suspend fun submitMockTestAnswer(attemptId: String, questionId: String, selectedOption: Int): Resource<Unit>
    suspend fun completeMockTest(attemptId: String): Resource<MockTestAttempt>
    fun getUserAttempts(userId: String): Flow<List<MockTestAttempt>>
    fun getAttemptsByMockTest(mockTestId: String, userId: String): Flow<List<MockTestAttempt>>
    suspend fun syncMockTests(): Resource<Unit>
}

interface PYQRepository {
    fun getAllPYQs(): Flow<List<com.example.prepsutra.domain.model.PreviousYearQuestion>>
    fun getPYQsBySubject(subject: String): Flow<List<com.example.prepsutra.domain.model.PreviousYearQuestion>>
    fun getPYQsByYear(year: Int): Flow<List<com.example.prepsutra.domain.model.PreviousYearQuestion>>
    fun getPYQsByExam(exam: String): Flow<List<com.example.prepsutra.domain.model.PreviousYearQuestion>>
    fun getBookmarkedPYQs(): Flow<List<com.example.prepsutra.domain.model.PreviousYearQuestion>>
    fun getAttemptedPYQs(): Flow<List<com.example.prepsutra.domain.model.PreviousYearQuestion>>
    suspend fun attemptPYQ(questionId: String, selectedAnswer: Int): Resource<Unit>
    suspend fun toggleBookmark(questionId: String): Resource<Unit>
    suspend fun getPYQAnalytics(userId: String): Flow<com.example.prepsutra.domain.model.PYQAnalytics?>
    suspend fun syncPYQs(): Resource<Unit>
}

interface LeaderboardRepository {
    fun getLeaderboard(type: String, period: String): Flow<com.example.prepsutra.domain.model.Leaderboard>
    suspend fun getUserRank(type: String, period: String, userId: String): Int?
    suspend fun syncLeaderboard(): Resource<Unit>
}

interface ResourceRepository {
    fun getAllResources(): Flow<List<com.example.prepsutra.domain.model.StudyResource>>
    fun getResourcesByCategory(categoryId: String): Flow<List<com.example.prepsutra.domain.model.StudyResource>>
    fun getResourcesByType(type: String): Flow<List<com.example.prepsutra.domain.model.StudyResource>>
    fun getBookmarkedResources(): Flow<List<com.example.prepsutra.domain.model.StudyResource>>
    fun getDownloadedResources(): Flow<List<com.example.prepsutra.domain.model.StudyResource>>
    suspend fun uploadResource(resource: com.example.prepsutra.domain.model.StudyResource): Resource<Unit>
    suspend fun downloadResource(resourceId: String): Resource<Unit>
    suspend fun toggleBookmark(resourceId: String): Resource<Unit>
    suspend fun rateResource(resourceId: String, rating: Float): Resource<Unit>
    suspend fun searchResources(query: String): Flow<List<com.example.prepsutra.domain.model.StudyResource>>
    suspend fun syncResources(): Resource<Unit>
}
