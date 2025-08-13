package com.example.prepsutra.data.local.dao

import androidx.room.*
import com.example.prepsutra.data.local.entities.MockTestAttemptEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MockTestAttemptDao {
    @Query("SELECT * FROM mock_test_attempts WHERE userId = :userId ORDER BY startTime DESC")
    fun getUserAttempts(userId: String): Flow<List<MockTestAttemptEntity>>

    @Query("SELECT * FROM mock_test_attempts WHERE mockTestId = :mockTestId AND userId = :userId ORDER BY startTime DESC")
    fun getAttemptsByMockTest(mockTestId: String, userId: String): Flow<List<MockTestAttemptEntity>>

    @Query("SELECT * FROM mock_test_attempts WHERE id = :id")
    suspend fun getAttemptById(id: String): MockTestAttemptEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAttempt(attempt: MockTestAttemptEntity)

    @Delete
    suspend fun deleteAttempt(attempt: MockTestAttemptEntity)
}
