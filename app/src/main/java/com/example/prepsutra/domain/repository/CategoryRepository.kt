package com.example.prepsutra.domain.repository

import com.example.prepsutra.domain.model.Category
import com.example.prepsutra.domain.model.Resource
import kotlinx.coroutines.flow.Flow

interface CategoryRepository {
    /**
     * Get all available categories
     */
    fun getAllCategories(): Flow<List<Category>>
    
    /**
     * Get a category by its ID
     */
    suspend fun getCategoryById(categoryId: String): Category?
    
    /**
     * Sync categories with the remote data source
     */
    suspend fun syncCategories(): Resource<Unit>
    
    /**
     * Get featured categories (e.g., for the dashboard)
     */
    fun getFeaturedCategories(limit: Int = 5): Flow<List<Category>>
    
    /**
     * Get subcategories for a parent category
     */
    fun getSubcategories(parentCategoryId: String): Flow<List<Category>>
    
    /**
     * Search categories by name or description
     */
    fun searchCategories(query: String): Flow<List<Category>>
}
