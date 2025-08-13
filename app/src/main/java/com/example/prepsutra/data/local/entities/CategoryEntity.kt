package com.example.prepsutra.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "categories")
data class CategoryEntity(
    @PrimaryKey
    val id: String,
    val name: String,
    val description: String,
    val imageUrl: String? = null,
    val questionCount: Int = 0,
    val isActive: Boolean = true,
    val sortOrder: Int = 0,
    val lastUpdated: Long = System.currentTimeMillis()
)
