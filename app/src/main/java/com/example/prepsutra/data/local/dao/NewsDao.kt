package com.example.prepsutra.data.local.dao

import androidx.room.*
import com.example.prepsutra.data.local.entities.NewsArticleEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface NewsDao {
    
    @Query("SELECT * FROM news_articles ORDER BY publishedAt DESC")
    fun getAllNews(): Flow<List<NewsArticleEntity>>
    
    @Query("SELECT * FROM news_articles WHERE category = :category ORDER BY publishedAt DESC")
    fun getNewsByCategory(category: String): Flow<List<NewsArticleEntity>>
    
    @Query("SELECT * FROM news_articles WHERE isBookmarked = 1 ORDER BY publishedAt DESC")
    fun getBookmarkedNews(): Flow<List<NewsArticleEntity>>
    
    @Query("SELECT * FROM news_articles WHERE title LIKE '%' || :searchQuery || '%' OR content LIKE '%' || :searchQuery || '%'")
    fun searchNews(searchQuery: String): Flow<List<NewsArticleEntity>>
    
    @Query("SELECT * FROM news_articles WHERE id = :articleId")
    suspend fun getNewsById(articleId: String): NewsArticleEntity?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNews(article: NewsArticleEntity)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNewsList(articles: List<NewsArticleEntity>)
    
    @Update
    suspend fun updateNews(article: NewsArticleEntity)
    
    @Query("UPDATE news_articles SET isBookmarked = :isBookmarked WHERE id = :articleId")
    suspend fun updateBookmarkStatus(articleId: String, isBookmarked: Boolean)
    
    @Query("UPDATE news_articles SET isRead = 1 WHERE id = :articleId")
    suspend fun markAsRead(articleId: String)
    
    @Query("DELETE FROM news_articles WHERE id = :articleId")
    suspend fun deleteNews(articleId: String)
    
    @Query("DELETE FROM news_articles WHERE publishedAt < :timestamp")
    suspend fun deleteOldNews(timestamp: Long)
    
    @Query("DELETE FROM news_articles")
    suspend fun deleteAllNews()
}
