package com.example.prepsutra.data.mappers

import com.example.prepsutra.data.local.entities.StudyPlanEntity
import com.example.prepsutra.domain.model.StudyPlan
import com.example.prepsutra.domain.model.StudySubject
import com.example.prepsutra.domain.model.StudyPlan.StudyGoal
import com.example.prepsutra.domain.model.StudyPlan.StudyGoal.GoalType
import com.example.prepsutra.domain.model.StudyPlan.StudySubject.Priority
import java.util.Date
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Mapper class to convert between [StudyPlanEntity] and [StudyPlan] domain model
 */
@Singleton
class StudyPlanMapper @Inject constructor() {
    
    /**
     * Maps a [StudyPlanEntity] to a [StudyPlan] domain model
     */
    fun toDomainModel(entity: StudyPlanEntity): StudyPlan {
        // For now, we'll create a default subject with the main category
        val defaultCategoryId = entity.categoryIds.firstOrNull() ?: "general_studies"
        
        val subjects = listOf(
            StudySubject(
                id = defaultCategoryId,
                name = defaultCategoryId.replace("_", " ").replaceFirstChar { it.uppercase() },
                categoryId = defaultCategoryId,
                priority = Priority.MEDIUM,
                allocatedHours = entity.dailyGoal * 2, // 2 hours per day
                completedHours = (entity.currentProgress * 2) / 100, // Proportional to progress
                topics = emptyList(),
                progress = entity.currentProgress / 100f
            )
        )
        
        val goals = listOf<StudyGoal>(
            StudyGoal(
                id = "${entity.id}_main_goal",
                title = "Complete ${entity.title}",
                description = "Complete the ${entity.title} study plan",
                targetDate = Date(entity.targetDate),
                isCompleted = entity.isCompleted,
                progress = entity.currentProgress / 100f,
                type = GoalType.STUDY
            )
        )
        
        return StudyPlan(
            id = entity.id,
            userId = entity.userId,
            title = entity.title,
            description = entity.description,
            targetExamDate = Date(entity.targetDate),
            dailyStudyHours = (entity.dailyGoal / 10).coerceAtLeast(1), // At least 1 hour
            subjects = subjects,
            goals = goals,
            isActive = entity.isActive,
            progress = (entity.currentProgress / 100f).coerceIn(0f, 1f),
            createdAt = Date(entity.createdAt),
            updatedAt = Date(entity.updatedAt)
        )
    }

    /**
     * Maps a [StudyPlan] domain model to a [StudyPlanEntity]
     */
    fun toEntity(domainModel: StudyPlan): StudyPlanEntity {
        // Calculate progress from subjects if available, otherwise use the direct progress
        val calculatedProgress = if (domainModel.subjects.isNotEmpty()) {
            (domainModel.subjects.sumOf { (it.progress * 100).toInt() } / domainModel.subjects.size).toInt()
        } else {
            (domainModel.progress * 100).toInt()
        }
        
        // Get unique category IDs from subjects
        val categoryIds = domainModel.subjects.map { it.categoryId }.distinct()
        
        return StudyPlanEntity(
            id = domainModel.id.ifEmpty { UUID.randomUUID().toString() },
            userId = domainModel.userId,
            title = domainModel.title,
            description = domainModel.description,
            categoryIds = if (categoryIds.isNotEmpty()) categoryIds else listOf("general_studies"),
            targetDate = domainModel.targetExamDate.time,
            dailyGoal = (domainModel.dailyStudyHours * 10).coerceAtLeast(1), // At least 1 question
            currentProgress = calculatedProgress.coerceIn(0, 100),
            totalQuestions = 100, // Default value, adjust as needed
            isActive = domainModel.isActive,
            isCompleted = domainModel.progress >= 1.0f,
            createdAt = domainModel.createdAt.time,
            updatedAt = System.currentTimeMillis() // Always update the timestamp
        )
    }
    
    /**
     * Updates an existing entity with values from a domain model
     */
    fun updateEntity(entity: StudyPlanEntity, domainModel: StudyPlan): StudyPlanEntity {
        return entity.copy(
            title = domainModel.title,
            description = domainModel.description,
            categoryIds = domainModel.subjects.map { it.categoryId }.distinct(),
            targetDate = domainModel.targetExamDate.time,
            dailyGoal = (domainModel.dailyStudyHours * 10).coerceAtLeast(1),
            currentProgress = (domainModel.progress * 100).toInt().coerceIn(0, 100),
            isActive = domainModel.isActive,
            isCompleted = domainModel.progress >= 1.0f,
            updatedAt = System.currentTimeMillis()
        )
    }
}
