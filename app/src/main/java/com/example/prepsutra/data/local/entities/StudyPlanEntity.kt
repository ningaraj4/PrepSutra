package com.example.prepsutra.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.example.prepsutra.data.local.converters.ListConverter

@Entity(tableName = "study_plans")
@TypeConverters(ListConverter::class)
data class StudyPlanEntity(
    @PrimaryKey
    val id: String,
    val userId: String,
    val title: String,
    val description: String,
    val categoryIds: List<String>,
    val targetDate: Long,
    val dailyGoal: Int, // questions per day
    val currentProgress: Int = 0,
    val totalQuestions: Int,
    val isActive: Boolean = true,
    val isCompleted: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)
