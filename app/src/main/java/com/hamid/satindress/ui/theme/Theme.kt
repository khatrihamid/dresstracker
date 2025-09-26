package com.hamid.satindress.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Color(0xFF0369A1),     // strong blue
    onPrimary = Color.White,
    secondary = Color(0xFF10B981),   // green
    onSecondary = Color.White,
    background = Color(0xFFF1F5F9),   // light gray
    onBackground = Color(0xFF0F172A),
    surface = Color.White,
    onSurface = Color(0xFF0F172A)
)

@Composable
fun SatindressTrackerTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = MaterialTheme.typography,  // default, can replace
        content = content
    )
}
