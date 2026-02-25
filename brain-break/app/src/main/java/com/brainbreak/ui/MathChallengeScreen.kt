package com.brainbreak.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.brainbreak.challenge.MathProblem
import com.brainbreak.ui.theme.BrightGreen
import com.brainbreak.ui.theme.BrightOrange
import com.brainbreak.ui.theme.BrightYellow
import kotlinx.coroutines.delay

@Composable
fun MathChallengeScreen(
    problem: MathProblem,
    onCorrect: () -> Unit,
    onWrong: () -> Unit
) {
    var selectedIndex by remember { mutableStateOf<Int?>(null) }
    var showFeedback by remember { mutableStateOf(false) }
    var isCorrect by remember { mutableStateOf(false) }
    var feedbackVisible by remember { mutableStateOf(false) }

    LaunchedEffect(showFeedback) {
        if (showFeedback) {
            feedbackVisible = true
            delay(1500)
            if (isCorrect) onCorrect() else {
                showFeedback = false
                feedbackVisible = false
                selectedIndex = null
                onWrong()
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BrightYellow),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Text(
                text = "🧮 Math Time!",
                style = MaterialTheme.typography.headlineLarge,
                color = Color(0xFF1A1A1A)
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(8.dp)
            ) {
                Text(
                    text = problem.question,
                    style = MaterialTheme.typography.displayLarge.copy(fontSize = 48.sp),
                    color = Color(0xFF1A1A1A),
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(32.dp)
                )
            }

            Text(
                text = "Pick the correct answer:",
                style = MaterialTheme.typography.titleLarge,
                color = Color(0xFF333333)
            )

            val choiceColors = listOf(
                Color(0xFF2979FF), Color(0xFFFF6D00),
                Color(0xFF00C853), Color(0xFFAA00FF)
            )

            problem.choices.chunked(2).forEachIndexed { rowIdx, row ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    row.forEachIndexed { colIdx, choice ->
                        val globalIdx = rowIdx * 2 + colIdx
                        Button(
                            onClick = {
                                if (!showFeedback) {
                                    selectedIndex = globalIdx
                                    isCorrect = (globalIdx == problem.correctIndex)
                                    showFeedback = true
                                }
                            },
                            modifier = Modifier
                                .weight(1f)
                                .height(72.dp),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (showFeedback && selectedIndex == globalIdx) {
                                    if (isCorrect) BrightGreen else Color.Red
                                } else {
                                    choiceColors[globalIdx % choiceColors.size]
                                }
                            )
                        ) {
                            Text(
                                text = choice.toString(),
                                style = MaterialTheme.typography.headlineMedium,
                                color = Color.White
                            )
                        }
                    }
                }
            }

            AnimatedVisibility(
                visible = feedbackVisible,
                enter = fadeIn() + scaleIn()
            ) {
                Text(
                    text = if (isCorrect) "🎉 Great job!" else "😊 Try again, you can do it!",
                    style = MaterialTheme.typography.headlineMedium,
                    color = if (isCorrect) BrightGreen else BrightOrange,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}
