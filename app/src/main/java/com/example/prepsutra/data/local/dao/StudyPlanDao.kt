package com.example.prepsutra.data.local.dao

import androidx.room.*
import com.example.prepsutra.data.local.entities.StudyPlanEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface StudyPlanDao {
    
    @Query("SELECT * FROM study_plans WHERE userId = :userId ORDER BY createdAt DESC")
    fun getStudyPlansByUser(userId: String): Flow<List<StudyPlanEntity>>
    
    @Query("SELECT * FROM study_plans WHERE userId = :userId AND isActive = 1 ORDER BY createdAt DESC")
    fun getActiveStudyPlans(userId: String): Flow<List<StudyPlanEntity>>
    
    @Query("SELECT * FROM study_plans WHERE id = :planId")
    suspend fun getStudyPlanById(planId: String): StudyPlanEntity?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertStudyPlan(studyPlan: StudyPlanEntity)
    
    @Update
    suspend fun updateStudyPlan(studyPlan: StudyPlanEntity)
    
    @Query("UPDATE study_plans SET currentProgress = :progress WHERE id = :planId")
    suspend fun updateProgress(planId: String, progress: Int)
    
    @Query("UPDATE study_plans SET isCompleted = 1 WHERE id = :planId")
    suspend fun markAsCompleted(planId: String)
    
    @Query("UPDATE study_plans SET isActive = 0 WHERE userId = :userId")
    suspend fun deactivateAllStudyPlans(userId: String)
    
    @Query("UPDATE study_plans SET isActive = 0 WHERE id = :planId")
    suspend fun deactivateStudyPlan(planId: String)
    
    @Query("UPDATE study_plans SET isActive = 1 WHERE id = :planId")
    suspend fun activateStudyPlan(planId: String)
    
    @Query("DELETE FROM study_plans WHERE id = :planId")
    suspend fun deleteStudyPlan(planId: String)
    
    @Query("DELETE FROM study_plans WHERE userId = :userId")
    suspend fun deleteStudyPlansByUser(userId: String)
}
