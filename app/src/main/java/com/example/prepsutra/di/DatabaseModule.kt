package com.example.prepsutra.di

import android.content.Context
import androidx.room.Room
import com.example.prepsutra.data.local.PrepSutraDatabase
import com.example.prepsutra.data.local.dao.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): PrepSutraDatabase {
        return Room.databaseBuilder(
            context,
            PrepSutraDatabase::class.java,
            PrepSutraDatabase.DATABASE_NAME
        )
        .fallbackToDestructiveMigration()
        .build()
    }

    @Provides
    fun provideUserDao(database: PrepSutraDatabase): UserDao = database.userDao()

    @Provides
    fun provideCategoryDao(database: PrepSutraDatabase): CategoryDao = database.categoryDao()

    @Provides
    fun provideQuestionDao(database: PrepSutraDatabase): QuestionDao = database.questionDao()

    @Provides
    fun provideNewsDao(database: PrepSutraDatabase): NewsDao = database.newsDao()

    @Provides
    fun provideStudyPlanDao(database: PrepSutraDatabase): StudyPlanDao = database.studyPlanDao()

    @Provides
    fun provideMockTestDao(database: PrepSutraDatabase): MockTestDao = database.mockTestDao()

    @Provides
    fun provideMockTestAttemptDao(database: PrepSutraDatabase): MockTestAttemptDao = database.mockTestAttemptDao()

    @Provides
    fun provideStudySessionDao(database: PrepSutraDatabase): StudySessionDao = database.studySessionDao()

    @Provides
    fun providePreviousYearQuestionDao(database: PrepSutraDatabase): PreviousYearQuestionDao = database.previousYearQuestionDao()

    @Provides
    fun provideStudyResourceDao(database: PrepSutraDatabase): StudyResourceDao = database.studyResourceDao()

    @Provides
    fun provideBookmarkDao(database: PrepSutraDatabase): BookmarkDao = database.bookmarkDao()

    @Provides
    fun provideUserPointsDao(database: PrepSutraDatabase): UserPointsDao = database.userPointsDao()

    @Provides
    fun provideLeaderboardDao(database: PrepSutraDatabase): LeaderboardDao = database.leaderboardDao()
}
