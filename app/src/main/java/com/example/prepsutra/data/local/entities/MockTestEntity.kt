package com.example.prepsutra.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.example.prepsutra.data.local.converters.DateConverter
import com.example.prepsutra.data.local.converters.ListConverter
import com.example.prepsutra.data.local.converters.MapConverter
import java.util.Date

@Entity(tableName = "mock_tests")
@TypeConverters(DateConverter::class, ListConverter::class)
data class MockTestEntity(
    @PrimaryKey val id: String,
    val title: String,
    val description: String,
    val categoryId: String,
    val categoryName: String,
    val duration: Int,
    val totalMarks: Int,
    val difficulty: String,
    val instructions: List<String>,
    val isAttempted: Boolean = false,
    val bestScore: Int? = null,
    val attemptsCount: Int = 0,
    val createdAt: Date,
    val updatedAt: Date
)

@Entity(tableName = "mock_test_attempts")
@TypeConverters(DateConverter::class, MapConverter::class)
data class MockTestAttemptEntity(
    @PrimaryKey val id: String,
    val mockTestId: String,
    val userId: String,
    val answers: Map<String, Int>,
    val score: Int,
    val totalQuestions: Int,
    val correctAnswers: Int,
    val timeSpent: Int,
    val startTime: Date,
    val endTime: Date,
    val isCompleted: Boolean,
    val accuracy: Float,
    val rank: Int? = null,
    val percentile: Float? = null
)

@Entity(tableName = "study_subjects")
@TypeConverters(ListConverter::class)
data class StudySubjectEntity(
    @PrimaryKey val id: String,
    val studyPlanId: String,
    val name: String,
    val categoryId: String,
    val priority: String,
    val allocatedHours: Int,
    val completedHours: Int,
    val progress: Float
)

@Entity(tableName = "study_sessions")
@TypeConverters(DateConverter::class)
data class StudySessionEntity(
    @PrimaryKey val id: String,
    val userId: String,
    val studyPlanId: String,
    val subjectId: String,
    val topicId: String?,
    val startTime: Date,
    val endTime: Date?,
    val duration: Int,
    val notes: String?,
    val productivity: Int,
    val isCompleted: Boolean
)

@Entity(tableName = "previous_year_questions")
@TypeConverters(DateConverter::class, ListConverter::class)
data class PreviousYearQuestionEntity(
    @PrimaryKey val id: String,
    val questionText: String,
    val options: List<String>,
    val correctAnswer: Int,
    val explanation: String,
    val detailedSolution: String,
    val year: Int,
    val exam: String,
    val paper: String,
    val subject: String,
    val topic: String,
    val difficulty: String,
    val marks: Int,
    val timeToSolve: Int,
    val isBookmarked: Boolean = false,
    val userAnswer: Int? = null,
    val isAttempted: Boolean = false,
    val isCorrect: Boolean? = null,
    val attemptedAt: Date? = null,
    val tags: List<String>
)

@Entity(tableName = "study_resources")
@TypeConverters(DateConverter::class, ListConverter::class)
data class StudyResourceEntity(
    @PrimaryKey val id: String,
    val title: String,
    val description: String,
    val type: String,
    val fileUrl: String?,
    val fileName: String?,
    val fileSize: Long?,
    val mimeType: String?,
    val categoryId: String,
    val categoryName: String,
    val subjectId: String?,
    val topicId: String?,
    val uploadedBy: String,
    val uploaderName: String,
    val isPublic: Boolean,
    val downloadCount: Int,
    val rating: Float,
    val ratingCount: Int,
    val tags: List<String>,
    val isBookmarked: Boolean = false,
    val isDownloaded: Boolean = false,
    val localPath: String?,
    val createdAt: Date,
    val updatedAt: Date
)

@Entity(tableName = "bookmarks")
@TypeConverters(DateConverter::class, ListConverter::class)
data class BookmarkEntity(
    @PrimaryKey val id: String,
    val userId: String,
    val resourceId: String?,
    val questionId: String?,
    val newsId: String?,
    val type: String,
    val title: String,
    val description: String?,
    val tags: List<String>,
    val folderId: String?,
    val createdAt: Date,
    val notes: String?
)

@Entity(tableName = "user_points")
@TypeConverters(DateConverter::class, ListConverter::class)
data class UserPointsEntity(
    @PrimaryKey val userId: String,
    val totalPoints: Int,
    val dailyPoints: Int,
    val weeklyPoints: Int,
    val monthlyPoints: Int,
    val currentStreak: Int,
    val longestStreak: Int,
    val lastActivityDate: Date
)

@Entity(tableName = "leaderboard_entries")
@TypeConverters(DateConverter::class)
data class LeaderboardEntryEntity(
    @PrimaryKey val id: String,
    val type: String,
    val period: String,
    val rank: Int,
    val userId: String,
    val userName: String,
    val userAvatar: String?,
    val points: Int,
    val streak: Int,
    val accuracy: Float?,
    val lastUpdated: Date
)
