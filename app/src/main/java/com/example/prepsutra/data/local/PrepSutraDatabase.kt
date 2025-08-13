package com.example.prepsutra.data.local

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import android.content.Context
import com.example.prepsutra.data.local.converters.DateConverter
import com.example.prepsutra.data.local.converters.MapConverter
import com.example.prepsutra.data.local.converters.ListConverter
import com.example.prepsutra.data.local.dao.*
import com.example.prepsutra.data.local.entities.*

@Database(
    entities = [
        UserEntity::class,
        CategoryEntity::class,
        QuestionEntity::class,
        NewsArticleEntity::class,
        StudyPlanEntity::class,
        MockTestEntity::class,
        MockTestAttemptEntity::class,
        StudySubjectEntity::class,
        StudySessionEntity::class,
        PreviousYearQuestionEntity::class,
        StudyResourceEntity::class,
        BookmarkEntity::class,
        UserPointsEntity::class,
        LeaderboardEntryEntity::class
    ],
    version = 1,
    exportSchema = true
)
@TypeConverters(DateConverter::class, MapConverter::class, ListConverter::class)
abstract class PrepSutraDatabase : RoomDatabase() {
    
    abstract fun userDao(): UserDao
    abstract fun categoryDao(): CategoryDao
    abstract fun questionDao(): QuestionDao
    abstract fun newsDao(): NewsDao
    abstract fun studyPlanDao(): StudyPlanDao
    abstract fun mockTestDao(): MockTestDao
    abstract fun mockTestAttemptDao(): MockTestAttemptDao
    abstract fun studySessionDao(): StudySessionDao
    abstract fun previousYearQuestionDao(): PreviousYearQuestionDao
    abstract fun studyResourceDao(): StudyResourceDao
    abstract fun bookmarkDao(): BookmarkDao
    abstract fun userPointsDao(): UserPointsDao
    abstract fun leaderboardDao(): LeaderboardDao
    
    companion object {
        const val DATABASE_NAME = "prepsutra_database"
    }
}
