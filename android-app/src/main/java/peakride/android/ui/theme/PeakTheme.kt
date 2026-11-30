package peakride.android.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import peakride.android.ui.tokens.PeakTokens.Color

@Composable
fun PeakTheme(dark: Boolean = true, content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (dark) darkColorScheme() else lightColorScheme(),
        typography = androidx.compose.material3.Typography,
        content = content
    )
}

private fun darkColorScheme() =
    androidx.compose.material3.ColorScheme(
        background = Color.BackgroundDark,
        surface = Color.SurfaceBright,
        onBackground = Color.TextPrimary,
        onSurface = Color.TextPrimary,
        primary = Color.AccentPrimary,
        onPrimary = Color(0xFF001218),
        secondary = Color(0xFF2A323E),
        onSecondary = Color.TextPrimary,
        surfaceVariant = Color.SurfaceGlass,
        error = Color.Danger,
        onError = Color(0xFFFFFFFF)
    )

private fun lightColorScheme() =
    androidx.compose.material3.ColorScheme(
        background = Color(0xFFF5F7FA),
        surface = Color(0xFFFFFFFF),
        onBackground = Color(0xFF0B1018),
        onSurface = Color(0xFF0B1018),
        primary = Color.AccentPrimary,
        onPrimary = Color(0xFF001218),
        secondary = Color(0xFFD7DEE6),
        onSecondary = Color(0xFF0B1018),
        surfaceVariant = Color(0xFFE4E9EE),
        error = Color.Danger,
        onError = Color(0xFFFFFFFF)
    )

/** Glass surface container (placeholder tier; real glass renderer per platform API). */
@Composable
fun PeakGlassSurface(
    modifier: Modifier = Modifier,
    tint: Color = Color.SurfaceGlass,
    border: Color = Color.GlassBorder,
    content: @Composable () -> Unit
) {
    Surface(
        modifier = modifier.fillMaxSize(),
        color = tint,
        contentColor = Color.TextPrimary
    ) {
        content()
    }
}

/** Frosted light surface variant. */
@Composable
fun PeakFrostSurface(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Surface(
        modifier = modifier.fillMaxSize(),
        color = Color.SurfaceGlassLight,
        contentColor = Color.TextPrimary
    ) {
        content()
    }
}
