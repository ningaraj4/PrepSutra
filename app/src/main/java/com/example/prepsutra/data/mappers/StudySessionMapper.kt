package com.example.prepsutra.data.mappers

import com.example.prepsutra.data.local.entities.StudySessionEntity
import com.example.prepsutra.domain.model.StudySession
import java.util.*

class StudySessionMapper {
    fun toEntity(domainModel: StudySession): StudySessionEntity {
        return StudySessionEntity(
            id = domainModel.id,
            userId = domainModel.userId,
            studyPlanId = domainModel.studyPlanId,
            subjectId = domainModel.subjectId,
            topicId = domainModel.topicId,
            startTime = domainModel.startTime.time,
            endTime = domainModel.endTime?.time,
            durationMinutes = domainModel.durationMinutes,
            notes = domainModel.notes,
            createdAt = domainModel.createdAt.time,
            updatedAt = domainModel.updatedAt.time
        )
    }

    fun toDomainModel(entity: StudySessionEntity): StudySession {
        return StudySession(
            id = entity.id,
            userId = entity.userId,
            studyPlanId = entity.studyPlanId,
            subjectId = entity.subjectId,
            topicId = entity.topicId,
            startTime = Date(entity.startTime),
            endTime = entity.endTime?.let { Date(it) },
            durationMinutes = entity.durationMinutes,
            notes = entity.notes,
            createdAt = Date(entity.createdAt),
            updatedAt = Date(entity.updatedAt)
        )
    }
}
