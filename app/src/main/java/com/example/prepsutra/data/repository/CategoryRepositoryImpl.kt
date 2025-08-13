package com.example.prepsutra.data.repository

import com.example.prepsutra.data.local.dao.CategoryDao
import com.example.prepsutra.data.mappers.toDomain
import com.example.prepsutra.data.mappers.toEntity
import com.example.prepsutra.data.remote.api.PrepSutraApiService
import com.example.prepsutra.domain.model.Category
import com.example.prepsutra.domain.model.Resource
import com.example.prepsutra.domain.repository.CategoryRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CategoryRepositoryImpl @Inject constructor(
    private val apiService: PrepSutraApiService,
    private val categoryDao: CategoryDao
) : CategoryRepository {

    override fun getAllCategories(): Flow<List<Category>> {
        return categoryDao.getAllCategories().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun searchCategories(query: String): Flow<List<Category>> {
        return categoryDao.searchCategories(query).map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun syncCategories(): Resource<Unit> {
        return try {
            val response = apiService.getCategories()
            if (response.isSuccessful && response.body()?.success == true) {
                val categories = response.body()!!.categories.map { it.toEntity() }
                categoryDao.insertCategories(categories)
                Resource.Success(Unit)
            } else {
                Resource.Error("Failed to sync categories")
            }
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Network error during sync")
        }
    }
}
