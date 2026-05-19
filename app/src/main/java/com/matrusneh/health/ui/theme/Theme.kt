package com.matrusneh.health.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = DeepPurple,
    secondary = Pink40,
    tertiary = SoftPurple,
    background = White,
    surface = LightPink,
    onPrimary = White,
    onSecondary = White,
    onTertiary = DeepPurple,
    onBackground = DeepPurple,
    onSurface = DeepPurple
)

@Composable
fun MatruSnehHealthTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}
