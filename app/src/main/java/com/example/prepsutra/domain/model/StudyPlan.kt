package com.example.prepsutra.domain.model

import java.util.Date

data class StudyPlan(
    val id: String,
    val userId: String,
    val title: String,
    val description: String,
    val targetExamDate: Date,
    val dailyStudyHours: Int,
    val subjects: List<StudySubject>,
    val goals: List<StudyGoal>,
    val isActive: Boolean,
    val progress: Float, // 0.0 to 1.0
    val createdAt: Date,
    val updatedAt: Date
)

data class StudySubject(
    val id: String,
    val name: String,
    val categoryId: String,
    val priority: Priority,
    val allocatedHours: Int,
    val completedHours: Int,
    val topics: List<StudyTopic>,
    val progress: Float
)

data class StudyTopic(
    val id: String,
    val name: String,
    val estimatedHours: Int,
    val completedHours: Int,
    val isCompleted: Boolean,
    val resources: List<String>,
    val notes: String?
)

data class StudyGoal(
    val id: String,
    val title: String,
    val description: String,
    val targetDate: Date,
    val isCompleted: Boolean,
    val progress: Float,
    val type: GoalType
)

data class StudySession(
    val id: String,
    val userId: String,
    val studyPlanId: String,
    val subjectId: String,
    val topicId: String?,
    val startTime: Date,
    val endTime: Date?,
    val duration: Int, // in minutes
    val notes: String?,
    val productivity: Int, // 1-5 rating
    val isCompleted: Boolean
)

data class StudySchedule(
    val id: String,
    val studyPlanId: String,
    val date: Date,
    val sessions: List<ScheduledSession>,
    val isCompleted: Boolean,
    val completionRate: Float
)

data class ScheduledSession(
    val id: String,
    val subjectId: String,
    val topicId: String?,
    val startTime: String, // HH:mm format
    val endTime: String,
    val duration: Int,
    val isCompleted: Boolean,
    val actualDuration: Int?
)

enum class Priority {
    LOW, MEDIUM, HIGH, CRITICAL
}

enum class GoalType {
    DAILY, WEEKLY, MONTHLY, EXAM_SPECIFIC, TOPIC_COMPLETION, SCORE_TARGET
}
