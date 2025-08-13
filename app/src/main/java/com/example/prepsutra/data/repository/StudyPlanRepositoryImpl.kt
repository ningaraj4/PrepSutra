package com.example.prepsutra.data.repository

import com.example.prepsutra.data.local.dao.StudyPlanDao
import com.example.prepsutra.data.local.dao.StudySessionDao
import com.example.prepsutra.data.local.entities.StudyPlanEntity
import com.example.prepsutra.data.local.entities.StudySessionEntity
import com.example.prepsutra.data.mappers.StudyPlanMapper
import com.example.prepsutra.data.mappers.StudySessionMapper
import com.example.prepsutra.domain.model.StudyPlan
import com.example.prepsutra.domain.model.StudySession
import com.example.prepsutra.domain.model.Resource
import com.example.prepsutra.domain.repository.StudyPlanRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import java.util.*
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class StudyPlanRepositoryImpl @Inject constructor(
    private val studyPlanDao: StudyPlanDao,
    private val studySessionDao: StudySessionDao,
    private val studyPlanMapper: StudyPlanMapper,
    private val studySessionMapper: StudySessionMapper
) : StudyPlanRepository {
    
    private companion object {
        const val TAG = "StudyPlanRepositoryImpl"
    }

    override fun getStudyPlansByUser(userId: String): Flow<List<StudyPlan>> {
        return studyPlanDao.getStudyPlansByUser(userId)
            .map { entities ->
                entities.map { entity ->
                    studyPlanMapper.toDomainModel(entity)
                }
            }
    }
    
    override suspend fun getStudyPlanById(planId: String): StudyPlan? {
        return studyPlanDao.getStudyPlanById(planId)?.let { entity ->
            studyPlanMapper.toDomainModel(entity)
        }
    }

    override fun getActiveStudyPlans(userId: String): Flow<List<StudyPlan>> {
        return studyPlanDao.getActiveStudyPlans(userId)
            .map { entities ->
                entities.map { entity ->
                    studyPlanMapper.toDomainModel(entity)
                }
            }
    }

    override suspend fun createStudyPlan(studyPlan: StudyPlan): Resource<StudyPlan> {
        return try {
            val entity = studyPlanMapper.toEntity(studyPlan).copy(
                id = UUID.randomUUID().toString(),
                createdAt = System.currentTimeMillis(),
                updatedAt = System.currentTimeMillis()
            )
            studyPlanDao.insertStudyPlan(entity)
            val createdPlan = studyPlanMapper.toDomainModel(entity)
            Resource.Success(createdPlan)
        } catch (e: Exception) {
            Resource.Error("Failed to create study plan: ${e.message}")
        }
    }

    override suspend fun updateStudyPlan(studyPlan: StudyPlan): Resource<StudyPlan> {
        return try {
            val existingEntity = studyPlanDao.getStudyPlanById(studyPlan.id)
                ?: return Resource.Error("Study plan not found")
                
            val updatedEntity = studyPlanMapper.toEntity(studyPlan).copy(
                updatedAt = System.currentTimeMillis()
            )
            
            studyPlanDao.updateStudyPlan(updatedEntity)
            val updatedPlan = studyPlanMapper.toDomainModel(updatedEntity)
            Resource.Success(updatedPlan)
        } catch (e: Exception) {
            Resource.Error("Failed to update study plan: ${e.message}")
        }
    }
    
    override suspend fun activateStudyPlan(planId: String): Resource<StudyPlan> {
        return try {
            val studyPlan = studyPlanDao.getStudyPlanById(planId)
                ?: return Resource.Error("Study plan not found")
                
            // First deactivate all active plans for this user
            studyPlanDao.deactivateAllStudyPlans(studyPlan.userId)
            
            // Then activate the selected plan
            val updatedEntity = studyPlan.copy(
                isActive = true,
                updatedAt = System.currentTimeMillis()
            )
            
            studyPlanDao.updateStudyPlan(updatedEntity)
            val activatedPlan = studyPlanMapper.toDomainModel(updatedEntity)
            Resource.Success(activatedPlan)
        } catch (e: Exception) {
            Resource.Error("Failed to activate study plan: ${e.message}")
        }
    }

    override suspend fun deleteStudyPlan(planId: String): Resource<Unit> {
        return try {
            val studyPlan = studyPlanDao.getStudyPlanById(planId)
                ?: return Resource.Error("Study plan not found")
                
            studyPlanDao.deleteStudyPlan(planId)
            Resource.Success(Unit)
        } catch (e: Exception) {
            Resource.Error("Failed to delete study plan: ${e.message}")
        }
    }

    override suspend fun updateProgress(planId: String, progress: Int): Resource<StudyPlan> {
        return try {
            val studyPlan = studyPlanDao.getStudyPlanById(planId)
                ?: return Resource.Error("Study plan not found")
                
            val isCompleted = progress >= 100
            val updatedEntity = studyPlan.copy(
                currentProgress = progress,
                isCompleted = isCompleted,
                updatedAt = System.currentTimeMillis()
            )
            
            studyPlanDao.updateStudyPlan(updatedEntity)
            val updatedPlan = studyPlanMapper.toDomainModel(updatedEntity)
            Resource.Success(updatedPlan)
        } catch (e: Exception) {
            Resource.Error("Failed to update progress: ${e.message}")
        }
    }
    
    // Study Session methods
    override suspend fun addStudySession(session: StudySession): Resource<StudySession> {
        return try {
            val entity = studySessionMapper.toEntity(session).copy(
                id = UUID.randomUUID().toString(),
                createdAt = System.currentTimeMillis()
            )
            studySessionDao.insertStudySession(entity)
            val createdSession = studySessionMapper.toDomainModel(entity)
            Resource.Success(createdSession)
        } catch (e: Exception) {
            Resource.Error("Failed to add study session: ${e.message}")
        }
    }
    
    override fun getStudySessions(userId: String): Flow<List<StudySession>> {
        return studySessionDao.getStudySessionsByUser(userId)
            .map { entities ->
                entities.map { entity ->
                    studySessionMapper.toDomainModel(entity)
                }
            }
    }
    
    override fun getStudySessionsByPlan(planId: String): Flow<List<StudySession>> {
        return studySessionDao.getStudySessionsByPlan(planId)
            .map { entities ->
                entities.map { entity ->
                    studySessionMapper.toDomainModel(entity)
                }
            }
    }

    override suspend fun syncStudyPlans(): Resource<Unit> {
        return try {
            // For now, just return success
            // In a real implementation, this would sync with a remote data source
            // and update local database accordingly
            Resource.Success(Unit)
        } catch (e: Exception) {
            Resource.Error("Failed to sync study plans: ${e.message}")
        }
    }
    
    // Helper method to get the current user ID
    // In a real app, this would come from a UserManager or AuthManager
    private fun getCurrentUserId(): String {
        // TODO: Replace with actual user ID from your auth system
        return "current_user_id"
    }
    
    override suspend fun getStudyPlanWithSessions(planId: String): Resource<Pair<StudyPlan, List<StudySession>>> {
        return try {
            val plan = studyPlanDao.getStudyPlanById(planId)
                ?: return Resource.Error("Study plan not found")
                
            val sessions = studySessionDao.getStudySessionsByPlan(planId)
                .first()
                .map { studySessionMapper.toDomainModel(it) }
                
            val domainPlan = studyPlanMapper.toDomainModel(plan)
            Resource.Success(Pair(domainPlan, sessions))
        } catch (e: Exception) {
            Resource.Error("Failed to get study plan with sessions: ${e.message}")
        }
    }
}
