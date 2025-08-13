package com.example.prepsutra.data.remote.dto

import com.google.gson.annotations.SerializedName

data class NewsArticleDto(
    @SerializedName("_id")
    val id: String,
    @SerializedName("title")
    val title: String,
    @SerializedName("content")
    val content: String,
    @SerializedName("summary")
    val summary: String?,
    @SerializedName("imageUrl")
    val imageUrl: String?,
    @SerializedName("sourceUrl")
    val sourceUrl: String?,
    @SerializedName("source")
    val source: String,
    @SerializedName("category")
    val category: String,
    @SerializedName("tags")
    val tags: List<String> = emptyList(),
    @SerializedName("publishedAt")
    val publishedAt: String,
    @SerializedName("createdAt")
    val createdAt: String,
    @SerializedName("updatedAt")
    val updatedAt: String
)

data class NewsResponse(
    @SerializedName("success")
    val success: Boolean,
    @SerializedName("articles")
    val articles: List<NewsArticleDto>,
    @SerializedName("total")
    val total: Int,
    @SerializedName("page")
    val page: Int,
    @SerializedName("totalPages")
    val totalPages: Int
)
