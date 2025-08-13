package com.example.prepsutra.domain.repository

import com.example.prepsutra.domain.model.StudyPlan
import com.example.prepsutra.domain.model.StudySession
import com.example.prepsutra.domain.model.Resource
import kotlinx.coroutines.flow.Flow

interface StudyPlanRepository {
    // Study Plan management
    fun getStudyPlansByUser(userId: String): Flow<List<StudyPlan>>
    fun getActiveStudyPlans(userId: String): Flow<List<StudyPlan>>
    suspend fun getStudyPlanById(planId: String): StudyPlan?
    suspend fun createStudyPlan(studyPlan: StudyPlan): Resource<StudyPlan>
    suspend fun updateStudyPlan(studyPlan: StudyPlan): Resource<StudyPlan>
    suspend fun activateStudyPlan(planId: String): Resource<StudyPlan>
    suspend fun deleteStudyPlan(planId: String): Resource<Unit>
    suspend fun updateProgress(planId: String, progress: Int): Resource<StudyPlan>
    
    // Study Session management
    suspend fun addStudySession(session: StudySession): Resource<StudySession>
    fun getStudySessions(userId: String): Flow<List<StudySession>>
    fun getStudySessionsByPlan(planId: String): Flow<List<StudySession>>
    suspend fun getStudyPlanWithSessions(planId: String): Resource<Pair<StudyPlan, List<StudySession>>>
    
    // Synchronization
    suspend fun syncStudyPlans(): Resource<Unit>
}
