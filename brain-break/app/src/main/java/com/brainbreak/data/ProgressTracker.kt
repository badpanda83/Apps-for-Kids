package com.brainbreak.data

import android.content.Context
import com.brainbreak.data.db.AppDatabase
import com.brainbreak.data.db.ChallengeResult
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class ProgressTracker(context: Context) {

    private val dao = AppDatabase.getInstance(context).challengeResultDao()
    private val scope = CoroutineScope(Dispatchers.IO)

    fun recordResult(type: String, correct: Boolean, difficulty: String) {
        scope.launch {
            dao.insert(
                ChallengeResult(
                    challengeType = type,
                    correct = correct,
                    difficulty = difficulty,
                    timestamp = System.currentTimeMillis()
                )
            )
        }
    }

    suspend fun getAll(): List<ChallengeResult> = dao.getAll()

    suspend fun getTotalCompleted(): Int = dao.countCorrect()

    suspend fun getAccuracyPercent(): Int {
        val total = dao.countAll()
        if (total == 0) return 0
        val correct = dao.countCorrect()
        return (correct * 100) / total
    }
}
