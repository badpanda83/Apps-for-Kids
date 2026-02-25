package com.brainbreak.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "challenge_results")
data class ChallengeResult(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val challengeType: String,
    val correct: Boolean,
    val difficulty: String,
    val timestamp: Long
)
