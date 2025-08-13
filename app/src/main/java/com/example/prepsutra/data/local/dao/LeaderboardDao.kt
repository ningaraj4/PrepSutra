package com.example.prepsutra.data.local.dao

import androidx.room.*
import com.example.prepsutra.data.local.entities.LeaderboardEntryEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface LeaderboardDao {
    @Query("SELECT * FROM leaderboard_entries WHERE type = :type AND period = :period ORDER BY rank ASC")
    fun getLeaderboard(type: String, period: String): Flow<List<LeaderboardEntryEntity>>

    @Query("SELECT * FROM leaderboard_entries WHERE type = :type AND period = :period AND userId = :userId")
    suspend fun getUserRank(type: String, period: String, userId: String): LeaderboardEntryEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLeaderboardEntries(entries: List<LeaderboardEntryEntity>)

    @Query("DELETE FROM leaderboard_entries WHERE type = :type AND period = :period")
    suspend fun clearLeaderboard(type: String, period: String)
}
