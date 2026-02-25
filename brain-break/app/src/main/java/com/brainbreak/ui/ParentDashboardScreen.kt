package com.brainbreak.ui

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.brainbreak.data.Difficulty
import com.brainbreak.data.ParentSettings
import com.brainbreak.data.ProgressTracker
import kotlinx.coroutines.launch

@Composable
fun ParentDashboardScreen(
    onStartService: () -> Unit,
    onStopService: () -> Unit
) {
    val context = LocalContext.current
    val settings = remember { ParentSettings(context) }
    val tracker = remember { ProgressTracker(context) }
    val scope = rememberCoroutineScope()

    var serviceEnabled by remember { mutableStateOf(settings.serviceEnabled) }
    var difficulty by remember { mutableStateOf(settings.difficulty) }
    var intervalMinutes by remember { mutableStateOf(settings.intervalMinutes) }
    var totalCompleted by remember { mutableStateOf(0) }
    var accuracy by remember { mutableStateOf(0) }
    var newPin by remember { mutableStateOf("") }
    var pinSaved by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        totalCompleted = tracker.getTotalCompleted()
        accuracy = tracker.getAccuracyPercent()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF3E5F5))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "⚙️ Parent Dashboard",
                style = MaterialTheme.typography.headlineLarge,
                color = Color(0xFF1A1A1A)
            )

            // Service control
            DashboardCard(title = "⏱️ Timer Service") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (serviceEnabled) "Service is running" else "Service is stopped",
                        style = MaterialTheme.typography.bodyLarge,
                        color = if (serviceEnabled) Color(0xFF00C853) else Color(0xFFE53935)
                    )
                    Switch(
                        checked = serviceEnabled,
                        onCheckedChange = { enabled ->
                            serviceEnabled = enabled
                            settings.serviceEnabled = enabled
                            if (enabled) onStartService() else onStopService()
                        }
                    )
                }
            }

            // Timer interval
            DashboardCard(title = "🕐 Break Interval: $intervalMinutes minutes") {
                Slider(
                    value = intervalMinutes.toFloat(),
                    onValueChange = {
                        intervalMinutes = it.toInt()
                        settings.intervalMinutes = it.toInt()
                    },
                    valueRange = 5f..60f,
                    steps = 10
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("5 min", style = MaterialTheme.typography.labelLarge)
                    Text("60 min", style = MaterialTheme.typography.labelLarge)
                }
            }

            // Difficulty
            DashboardCard(title = "📊 Difficulty Level") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Difficulty.values().forEach { diff ->
                        val selected = difficulty == diff
                        FilterChip(
                            selected = selected,
                            onClick = {
                                difficulty = diff
                                settings.difficulty = diff
                            },
                            label = {
                                Text(
                                    text = diff.name.lowercase()
                                        .replaceFirstChar { it.uppercaseChar() },
                                    style = MaterialTheme.typography.labelLarge
                                )
                            },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            // Stats
            DashboardCard(title = "📈 Progress Stats") {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    StatRow(label = "Challenges Completed", value = totalCompleted.toString())
                    StatRow(label = "Accuracy", value = "$accuracy%")
                    Button(
                        onClick = {
                            scope.launch {
                                totalCompleted = tracker.getTotalCompleted()
                                accuracy = tracker.getAccuracyPercent()
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Refresh Stats")
                    }
                }
            }

            // Change PIN
            DashboardCard(title = "🔑 Change PIN") {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedTextField(
                        value = newPin,
                        onValueChange = {
                            if (it.length <= 6) {
                                newPin = it
                                pinSaved = false
                            }
                        },
                        label = { Text("New PIN (4-6 digits)") },
                        visualTransformation = PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                        modifier = Modifier.fillMaxWidth()
                    )
                    Button(
                        onClick = {
                            if (newPin.length >= 4) {
                                settings.pin = newPin
                                pinSaved = true
                                newPin = ""
                            }
                        },
                        enabled = newPin.length >= 4,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Save PIN")
                    }
                    if (pinSaved) {
                        Text(
                            text = "✅ PIN saved successfully!",
                            color = Color(0xFF00C853),
                            style = MaterialTheme.typography.bodyLarge,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun DashboardCard(title: String, content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = Color(0xFF1A1A1A)
            )
            content()
        }
    }
}

@Composable
private fun StatRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = label, style = MaterialTheme.typography.bodyLarge, color = Color(0xFF555555))
        Text(text = value, style = MaterialTheme.typography.titleLarge, color = Color(0xFF1A1A1A))
    }
}
