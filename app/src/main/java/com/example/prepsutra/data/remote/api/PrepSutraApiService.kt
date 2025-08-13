package com.example.prepsutra.data.remote.api

import com.example.prepsutra.data.remote.dto.*
import retrofit2.Response
import retrofit2.http.*

interface PrepSutraApiService {
    
    // Authentication endpoints
    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequest): Response<AuthResponse>
    
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): Response<AuthResponse>
    
    @POST("auth/google-login")
    suspend fun googleLogin(@Body request: GoogleLoginRequest): Response<AuthResponse>
    
    @POST("auth/logout")
    suspend fun logout(): Response<ApiResponse>
    
    @GET("auth/profile")
    suspend fun getProfile(): Response<UserDto>
    
    // Categories endpoints
    @GET("categories")
    suspend fun getCategories(): Response<CategoriesResponse>
    
    // Questions endpoints
    @GET("questions")
    suspend fun getQuestions(
        @Query("category") categoryId: String? = null,
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 20,
        @Query("difficulty") difficulty: String? = null,
        @Query("year") year: Int? = null
    ): Response<QuestionsResponse>
    
    @GET("questions/random")
    suspend fun getRandomQuestions(
        @Query("category") categoryId: String,
        @Query("limit") limit: Int = 10
    ): Response<QuestionsResponse>
    
    @POST("questions/submit")
    suspend fun submitAnswer(@Body request: SubmitAnswerRequest): Response<SubmitAnswerResponse>
    
    // News endpoints
    @GET("news")
    suspend fun getNews(
        @Query("category") category: String? = null,
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 20
    ): Response<NewsResponse>
    
    @GET("news/search")
    suspend fun searchNews(
        @Query("q") query: String,
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 20
    ): Response<NewsResponse>
    
    // Progress endpoints
    @POST("progress/sync")
    suspend fun syncProgress(@Body request: ProgressSyncRequest): Response<ApiResponse>
    
    @GET("leaderboard")
    suspend fun getLeaderboard(
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 50
    ): Response<LeaderboardResponse>
}

data class ApiResponse(
    val success: Boolean,
    val message: String
)

data class ProgressSyncRequest(
    val totalQuestions: Int,
    val correctAnswers: Int,
    val streak: Int,
    val points: Int
)

data class LeaderboardResponse(
    val success: Boolean,
    val leaderboard: List<LeaderboardEntry>
)

data class LeaderboardEntry(
    val userId: String,
    val name: String,
    val profileImage: String?,
    val points: Int,
    val rank: Int
)
