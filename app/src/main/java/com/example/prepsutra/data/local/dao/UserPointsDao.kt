package com.example.prepsutra.data.local.dao

import androidx.room.*
import com.example.prepsutra.data.local.entities.UserPointsEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface UserPointsDao {
    @Query("SELECT * FROM user_points WHERE userId = :userId")
    fun getUserPoints(userId: String): Flow<UserPointsEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUserPoints(userPoints: UserPointsEntity)

    @Update
    suspend fun updateUserPoints(userPoints: UserPointsEntity)

    @Query("UPDATE user_points SET totalPoints = totalPoints + :points WHERE userId = :userId")
    suspend fun addPoints(userId: String, points: Int)

    @Query("UPDATE user_points SET currentStreak = :streak WHERE userId = :userId")
    suspend fun updateStreak(userId: String, streak: Int)
}
