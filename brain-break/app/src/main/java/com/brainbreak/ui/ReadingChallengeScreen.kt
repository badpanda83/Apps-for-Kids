package com.brainbreak.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.brainbreak.challenge.Story
import com.brainbreak.ui.theme.BrightGreen
import com.brainbreak.ui.theme.BrightOrange
import com.brainbreak.ui.theme.SoftPink
import kotlinx.coroutines.delay

@Composable
fun ReadingChallengeScreen(
    story: Story,
    onCorrect: () -> Unit,
    onWrong: () -> Unit
) {
    var showQuestion by remember { mutableStateOf(false) }
    var selectedIndex by remember { mutableStateOf<Int?>(null) }
    var showFeedback by remember { mutableStateOf(false) }
    var isCorrect by remember { mutableStateOf(false) }

    LaunchedEffect(showFeedback) {
        if (showFeedback) {
            delay(1500)
            if (isCorrect) onCorrect() else {
                showFeedback = false
                selectedIndex = null
                onWrong()
            }
        }
    }

    val scrollState = rememberScrollState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE8F5E9))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "📚 Reading Time!",
                style = MaterialTheme.typography.headlineLarge,
                color = Color(0xFF1A1A1A)
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(8.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = story.title,
                        style = MaterialTheme.typography.headlineMedium,
                        color = Color(0xFF1A1A1A),
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = story.body,
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color(0xFF333333)
                    )
                }
            }

            if (!showQuestion) {
                Button(
                    onClick = { showQuestion = true },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = BrightGreen)
                ) {
                    Text(
                        text = "I finished reading! ✅",
                        style = MaterialTheme.typography.titleLarge,
                        color = Color.White
                    )
                }
            }

            AnimatedVisibility(visible = showQuestion) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = SoftPink.copy(alpha = 0.2f))
                    ) {
                        Text(
                            text = "❓ " + story.question,
                            style = MaterialTheme.typography.titleLarge,
                            color = Color(0xFF1A1A1A),
                            modifier = Modifier.padding(16.dp)
                        )
                    }

                    val choiceColors = listOf(
                        Color(0xFF2979FF), Color(0xFFFF6D00),
                        Color(0xFF00C853), Color(0xFFAA00FF)
                    )

                    story.choices.forEachIndexed { index, choice ->
                        Button(
                            onClick = {
                                if (!showFeedback) {
                                    selectedIndex = index
                                    isCorrect = (index == story.correctAnswer)
                                    showFeedback = true
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 60.dp),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (showFeedback && selectedIndex == index) {
                                    if (isCorrect) BrightGreen else Color.Red
                                } else {
                                    choiceColors[index % choiceColors.size]
                                }
                            )
                        ) {
                            Text(
                                text = choice,
                                style = MaterialTheme.typography.bodyLarge,
                                color = Color.White,
                                textAlign = TextAlign.Center
                            )
                        }
                    }

                    if (showFeedback) {
                        AnimatedVisibility(
                            visible = true,
                            enter = fadeIn() + scaleIn()
                        ) {
                            Text(
                                text = if (isCorrect) "🎉 Awesome reading!" else "😊 Try again, you can do it!",
                                style = MaterialTheme.typography.headlineMedium,
                                color = if (isCorrect) BrightGreen else BrightOrange,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
