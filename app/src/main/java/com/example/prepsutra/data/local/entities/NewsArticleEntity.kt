package com.example.prepsutra.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.example.prepsutra.data.local.converters.ListConverter

@Entity(tableName = "news_articles")
@TypeConverters(ListConverter::class)
data class NewsArticleEntity(
    @PrimaryKey
    val id: String,
    val title: String,
    val content: String,
    val summary: String? = null,
    val imageUrl: String? = null,
    val sourceUrl: String? = null,
    val source: String,
    val category: String,
    val tags: List<String> = emptyList(),
    val isBookmarked: Boolean = false,
    val isRead: Boolean = false,
    val publishedAt: Long,
    val createdAt: Long = System.currentTimeMillis(),
    val lastUpdated: Long = System.currentTimeMillis()
)
