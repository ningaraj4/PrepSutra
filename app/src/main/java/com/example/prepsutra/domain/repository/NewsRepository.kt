package com.example.prepsutra.domain.repository

import com.example.prepsutra.domain.model.NewsArticle
import com.example.prepsutra.domain.model.Resource
import kotlinx.coroutines.flow.Flow

interface NewsRepository {
    fun getNews(category: String? = null): Flow<List<NewsArticle>>
    fun getBookmarkedNews(): Flow<List<NewsArticle>>
    suspend fun getNewsById(id: String): NewsArticle?
    suspend fun toggleBookmark(articleId: String): Resource<Unit>
    suspend fun markAsRead(articleId: String): Resource<Unit>
    suspend fun syncNews(): Resource<Unit>
}
