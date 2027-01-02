package com.example.dermarhythmai.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DermaRhythmLightColorScheme = lightColorScheme(
    primary = PrimaryPurple,
    onPrimary = PureWhite,
    primaryContainer = LavenderCard,
    onPrimaryContainer = DarkPurple,
    secondary = DarkPurple,
    onSecondary = PureWhite,
    secondaryContainer = SoftLilac,
    onSecondaryContainer = DeepPlum,
    tertiary = PastelPurple,
    onTertiary = DeepPlum,
    background = SoftLavender,
    onBackground = DarkPurple,
    surface = SoftLavender,
    onSurface = DeepPlum,
    surfaceVariant = LavenderCard,
    onSurfaceVariant = MutedPurple,
    outline = PastelPurple,
    outlineVariant = PaleOrchid,
    error = ErrorPlum,
    onError = PureWhite
)

/**
 * Full purple & lavender Material 3 theme for DermaRhythm AI.
 * Dynamic color is intentionally disabled so the brand palette remains
 * consistent across all Android versions and devices.
 */
@Composable
fun DermaRhythmAITheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DermaRhythmLightColorScheme,
        typography = DermaRhythmTypography,
        shapes = DermaRhythmShapes,
        content = content
    )
}
