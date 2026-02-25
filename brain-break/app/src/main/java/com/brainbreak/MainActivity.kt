package com.brainbreak

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.brainbreak.ui.ParentDashboardScreen
import com.brainbreak.ui.PinEntryScreen
import com.brainbreak.ui.theme.BrainBreakTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BrainBreakTheme {
                val navController = rememberNavController()
                NavHost(navController = navController, startDestination = "pin_entry") {
                    composable("pin_entry") {
                        PinEntryScreen(
                            onPinVerified = { navController.navigate("dashboard") {
                                popUpTo("pin_entry") { inclusive = true }
                            }}
                        )
                    }
                    composable("dashboard") {
                        ParentDashboardScreen(
                            onStartService = {
                                val intent = Intent(
                                    this@MainActivity,
                                    com.brainbreak.service.TimerService::class.java
                                ).apply { action = com.brainbreak.service.TimerService.ACTION_START }
                                startForegroundService(intent)
                            },
                            onStopService = {
                                val intent = Intent(
                                    this@MainActivity,
                                    com.brainbreak.service.TimerService::class.java
                                ).apply { action = com.brainbreak.service.TimerService.ACTION_STOP }
                                startService(intent)
                            }
                        )
                    }
                }
            }
        }
    }
}
