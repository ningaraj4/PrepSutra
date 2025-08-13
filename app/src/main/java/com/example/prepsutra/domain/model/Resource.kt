package com.example.prepsutra.domain.model

import java.util.Date

data class StudyResource(
    val id: String,
    val title: String,
    val description: String,
    val type: ResourceType,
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
    val updatedAt: Date,
    val metadata: ResourceMetadata?
)

data class ResourceMetadata(
    val pageCount: Int?,
    val duration: Int?, // for videos in seconds
    val language: String?,
    val difficulty: String?,
    val examRelevance: List<String>,
    val thumbnailUrl: String?
)

enum class ResourceType {
    PDF, VIDEO, AUDIO, IMAGE, DOCUMENT, PRESENTATION, SPREADSHEET, ARCHIVE, LINK, NOTE
}

data class ResourceFolder(
    val id: String,
    val name: String,
    val description: String?,
    val parentFolderId: String?,
    val userId: String,
    val isPublic: Boolean,
    val resources: List<StudyResource>,
    val subFolders: List<ResourceFolder>,
    val createdAt: Date,
    val updatedAt: Date
)

data class Bookmark(
    val id: String,
    val userId: String,
    val resourceId: String?,
    val questionId: String?,
    val newsId: String?,
    val type: BookmarkType,
    val title: String,
    val description: String?,
    val tags: List<String>,
    val folderId: String?,
    val createdAt: Date,
    val notes: String?
)

enum class BookmarkType {
    QUESTION, NEWS_ARTICLE, RESOURCE, PYQ, MOCK_TEST, STUDY_PLAN
}

data class UserPoints(
    val userId: String,
    val totalPoints: Int,
    val dailyPoints: Int,
    val weeklyPoints: Int,
    val monthlyPoints: Int,
    val currentStreak: Int,
    val longestStreak: Int,
    val lastActivityDate: Date,
    val pointsHistory: List<PointsEntry>,
    val achievements: List<Achievement>
)

data class PointsEntry(
    val id: String,
    val points: Int,
    val activity: String,
    val description: String,
    val date: Date,
    val multiplier: Float = 1.0f
)

data class Achievement(
    val id: String,
    val title: String,
    val description: String,
    val iconUrl: String,
    val points: Int,
    val unlockedAt: Date?,
    val isUnlocked: Boolean,
    val progress: Float,
    val requirement: String
)

data class Leaderboard(
    val id: String,
    val type: LeaderboardType,
    val period: LeaderboardPeriod,
    val entries: List<LeaderboardEntry>,
    val userRank: Int?,
    val totalParticipants: Int,
    val lastUpdated: Date
)

data class LeaderboardEntry(
    val rank: Int,
    val userId: String,
    val userName: String,
    val userAvatar: String?,
    val points: Int,
    val streak: Int,
    val accuracy: Float?,
    val isCurrentUser: Boolean = false
)

enum class LeaderboardType {
    OVERALL, QUIZ, MOCK_TEST, STUDY_TIME, STREAK
}

enum class LeaderboardPeriod {
    DAILY, WEEKLY, MONTHLY, ALL_TIME
}
