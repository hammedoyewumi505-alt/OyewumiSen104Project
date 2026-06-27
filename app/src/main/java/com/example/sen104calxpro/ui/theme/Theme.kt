package com.example.sen104calxpro.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = Primary,
    secondary = Accent,
    surface = Surface,
    background = Background,
    onPrimary = Color.White,
    onSecondary = Color.Black,
    onSurface = TextWhite,
    onBackground = TextWhite,
    surfaceVariant = Surface,
    onSurfaceVariant = TextSecondary
)

@Composable
fun Sen104CalxProTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = Typography,
        content = content
    )
}
