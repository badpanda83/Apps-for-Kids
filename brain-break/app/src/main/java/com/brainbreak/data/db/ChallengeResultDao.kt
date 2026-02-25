package com.brainbreak.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface ChallengeResultDao {

    @Insert
    suspend fun insert(result: ChallengeResult)

    @Query("SELECT * FROM challenge_results ORDER BY timestamp DESC")
    suspend fun getAll(): List<ChallengeResult>

    @Query("SELECT COUNT(*) FROM challenge_results")
    suspend fun countAll(): Int

    @Query("SELECT COUNT(*) FROM challenge_results WHERE correct = 1")
    suspend fun countCorrect(): Int
}
