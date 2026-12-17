package com.example.spotifyreverb.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val ReverbColors = darkColorScheme(
    primary = NeonLime,
    onPrimary = Ink,
    secondary = Lilac,
    onSecondary = Ink,
    background = Ink,
    onBackground = TextMain,
    surface = Surface,
    onSurface = TextMain,
    surfaceVariant = SurfaceHigh,
    onSurfaceVariant = TextMuted
)

/**
 * The redesign is dark only, so the system light/dark setting is ignored on purpose.
 */
@Composable
fun SpotifyReverbTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = ReverbColors,
        typography = ReverbTypography,
        content = content
    )
}
