package com.example.prepsutra.data.local.dao

import androidx.room.*
import com.example.prepsutra.data.local.entities.BookmarkEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface BookmarkDao {
    @Query("SELECT * FROM bookmarks WHERE userId = :userId ORDER BY createdAt DESC")
    fun getUserBookmarks(userId: String): Flow<List<BookmarkEntity>>

    @Query("SELECT * FROM bookmarks WHERE userId = :userId AND type = :type ORDER BY createdAt DESC")
    fun getBookmarksByType(userId: String, type: String): Flow<List<BookmarkEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBookmark(bookmark: BookmarkEntity)

    @Delete
    suspend fun deleteBookmark(bookmark: BookmarkEntity)

    @Query("DELETE FROM bookmarks WHERE userId = :userId AND resourceId = :resourceId")
    suspend fun deleteResourceBookmark(userId: String, resourceId: String)

    @Query("DELETE FROM bookmarks WHERE userId = :userId AND questionId = :questionId")
    suspend fun deleteQuestionBookmark(userId: String, questionId: String)
}
