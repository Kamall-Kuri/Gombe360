package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = TealDarkPrimary,
    secondary = TealDarkSecondary,
    tertiary = TealDarkTertiary,
    background = TealDarkBackground,
    surface = TealDarkSurface,
    onPrimary = Color(0xFF003732),
    onSecondary = Color(0xFF003732),
    onBackground = Color(0xFFE1E3E2),
    onSurface = Color(0xFFE1E3E2),
    surfaceVariant = Color(0xFF243533),
    onSurfaceVariant = Color(0xFFBFC9C7)
)

private val LightColorScheme = lightColorScheme(
    primary = TealLightPrimary,
    secondary = TealLightSecondary,
    tertiary = TealLightTertiary,
    background = TealLightBackground,
    surface = TealLightSurface,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = Color(0xFF191C1C),
    onSurface = Color(0xFF191C1C),
    surfaceVariant = Color(0xFFDAE5E3),
    onSurfaceVariant = Color(0xFF3F4947)
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Set default to false to showcase Gombe360's unique teal palette
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
