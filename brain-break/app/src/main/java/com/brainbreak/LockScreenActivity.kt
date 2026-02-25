package com.brainbreak

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.brainbreak.challenge.ChallengeType
import com.brainbreak.challenge.MathProblemGenerator
import com.brainbreak.challenge.StoryProvider
import com.brainbreak.data.ParentSettings
import com.brainbreak.data.ProgressTracker
import com.brainbreak.ui.MathChallengeScreen
import com.brainbreak.ui.ReadingChallengeScreen
import com.brainbreak.ui.theme.BrainBreakTheme

class LockScreenActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val settings = ParentSettings(this)
        val progressTracker = ProgressTracker(this)
        val challengeType = if (Math.random() < 0.5) ChallengeType.MATH else ChallengeType.READING
        val difficulty = settings.difficulty

        setContent {
            BrainBreakTheme {
                var currentChallenge by remember { mutableStateOf(challengeType) }

                when (currentChallenge) {
                    ChallengeType.MATH -> {
                        val problem = remember { MathProblemGenerator.generate(difficulty) }
                        MathChallengeScreen(
                            problem = problem,
                            onCorrect = {
                                progressTracker.recordResult(ChallengeType.MATH.name, true, difficulty.name)
                                finish()
                            },
                            onWrong = {
                                progressTracker.recordResult(ChallengeType.MATH.name, false, difficulty.name)
                            }
                        )
                    }
                    ChallengeType.READING -> {
                        val story = remember { StoryProvider.getRandomStory(this) }
                        if (story != null) {
                            ReadingChallengeScreen(
                                story = story,
                                onCorrect = {
                                    progressTracker.recordResult(ChallengeType.READING.name, true, difficulty.name)
                                    finish()
                                },
                                onWrong = {
                                    progressTracker.recordResult(ChallengeType.READING.name, false, difficulty.name)
                                }
                            )
                        } else {
                            // Fallback to math if no stories available
                            currentChallenge = ChallengeType.MATH
                        }
                    }
                }
            }
        }
    }

    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        // Prevent dismissing the lock screen with back button
    }
}
