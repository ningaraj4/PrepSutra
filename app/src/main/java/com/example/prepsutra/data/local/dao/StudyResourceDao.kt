package com.example.prepsutra.data.local.dao

import androidx.room.*
import com.example.prepsutra.data.local.entities.StudyResourceEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface StudyResourceDao {
    @Query("SELECT * FROM study_resources ORDER BY createdAt DESC")
    fun getAllResources(): Flow<List<StudyResourceEntity>>

    @Query("SELECT * FROM study_resources WHERE categoryId = :categoryId ORDER BY createdAt DESC")
    fun getResourcesByCategory(categoryId: String): Flow<List<StudyResourceEntity>>

    @Query("SELECT * FROM study_resources WHERE type = :type ORDER BY createdAt DESC")
    fun getResourcesByType(type: String): Flow<List<StudyResourceEntity>>

    @Query("SELECT * FROM study_resources WHERE isBookmarked = 1 ORDER BY createdAt DESC")
    fun getBookmarkedResources(): Flow<List<StudyResourceEntity>>

    @Query("SELECT * FROM study_resources WHERE isDownloaded = 1 ORDER BY createdAt DESC")
    fun getDownloadedResources(): Flow<List<StudyResourceEntity>>

    @Query("SELECT * FROM study_resources WHERE title LIKE '%' || :query || '%' OR description LIKE '%' || :query || '%'")
    fun searchResources(query: String): Flow<List<StudyResourceEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertResource(resource: StudyResourceEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertResources(resources: List<StudyResourceEntity>)

    @Update
    suspend fun updateResource(resource: StudyResourceEntity)

    @Query("UPDATE study_resources SET isBookmarked = :isBookmarked WHERE id = :id")
    suspend fun updateBookmarkStatus(id: String, isBookmarked: Boolean)

    @Delete
    suspend fun deleteResource(resource: StudyResourceEntity)
}
