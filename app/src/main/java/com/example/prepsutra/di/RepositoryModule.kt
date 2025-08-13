package com.example.prepsutra.di

import com.example.prepsutra.data.repository.AuthRepositoryImpl
import com.example.prepsutra.data.repository.CategoryRepositoryImpl
import com.example.prepsutra.data.repository.QuestionRepositoryImpl
import com.example.prepsutra.data.repository.StudyPlanRepositoryImpl
import com.example.prepsutra.domain.repository.AuthRepository
import com.example.prepsutra.domain.repository.CategoryRepository
import com.example.prepsutra.domain.repository.QuestionRepository
import com.example.prepsutra.domain.repository.StudyPlanRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindAuthRepository(
        authRepositoryImpl: AuthRepositoryImpl
    ): AuthRepository

    @Binds
    @Singleton
    abstract fun bindQuestionRepository(
        questionRepositoryImpl: QuestionRepositoryImpl
    ): QuestionRepository

    @Binds
    @Singleton
    abstract fun bindCategoryRepository(
        categoryRepositoryImpl: CategoryRepositoryImpl
    ): CategoryRepository
    
    @Binds
    @Singleton
    abstract fun bindStudyPlanRepository(
        studyPlanRepositoryImpl: StudyPlanRepositoryImpl
    ): StudyPlanRepository
}
