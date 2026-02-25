package com.brainbreak.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val BrightYellow = Color(0xFFFFD600)
val BrightOrange = Color(0xFFFF6D00)
val BrightGreen = Color(0xFF00C853)
val BrightBlue = Color(0xFF2979FF)
val BrightPurple = Color(0xFFAA00FF)
val SoftPink = Color(0xFFFF4081)
val LightBackground = Color(0xFFFFF9C4)

private val LightColorScheme = lightColorScheme(
    primary = BrightBlue,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFBBDEFB),
    secondary = BrightOrange,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFFE0B2),
    tertiary = BrightGreen,
    background = LightBackground,
    surface = Color.White,
    onBackground = Color(0xFF1A1A1A),
    onSurface = Color(0xFF1A1A1A)
)

private val DarkColorScheme = darkColorScheme(
    primary = BrightBlue,
    secondary = BrightOrange,
    tertiary = BrightGreen
)

@Composable
fun BrainBreakTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
