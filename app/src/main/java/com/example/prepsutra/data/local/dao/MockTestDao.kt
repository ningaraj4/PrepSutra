package com.example.prepsutra.data.local.dao

import androidx.room.*
import com.example.prepsutra.data.local.entities.MockTestEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MockTestDao {
    @Query("SELECT * FROM mock_tests ORDER BY createdAt DESC")
    fun getAllMockTests(): Flow<List<MockTestEntity>>

    @Query("SELECT * FROM mock_tests WHERE categoryId = :categoryId ORDER BY createdAt DESC")
    fun getMockTestsByCategory(categoryId: String): Flow<List<MockTestEntity>>

    @Query("SELECT * FROM mock_tests WHERE id = :id")
    suspend fun getMockTestById(id: String): MockTestEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMockTest(mockTest: MockTestEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMockTests(mockTests: List<MockTestEntity>)

    @Delete
    suspend fun deleteMockTest(mockTest: MockTestEntity)

    @Query("DELETE FROM mock_tests")
    suspend fun deleteAllMockTests()
}
