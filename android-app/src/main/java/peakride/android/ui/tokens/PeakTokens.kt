package peakride.android.ui.tokens

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** Centralized design tokens. No hard-coded colors inside screens. */
object PeakTokens {
    /** Color */
    object Color {
        val BackgroundDark = Color(0xFF05070A) // near-black AMOLED
        val BackgroundDarkVariant = Color(0xFF0A0F18)
        val SurfaceGlass = Color(0x1AFFFFFF)
        val SurfaceGlassLight = Color(0x0DFFFFFF)
        val SurfaceBright = Color(0xFF171D26)
        val TextPrimary = Color(0xFFFFFFFF)
        val TextSecondary = Color(0xFF9AA5B1)
        val TextMuted = Color(0xFF5A6470)
        val AccentPrimary = Color(0xFF7FD4FF) // cyber-cyan accent
        val AccentGlow = Color(0x227FD4FF)
        val EdgeGlow = Color(0x33FFFFFF)
        val GlassBorder = Color(0x2AFFFFFF)
        val ChartLine = Color(0xFF7FD4FF)
        val ChartGlow = Color(0x227FD4FF)
        val Success = Color(0xFF2FD48C)
        val Warning = Color(0xFFFFC857)
        val Danger = Color(0xFFFF4D4F)
        val Neutral = Color(0xFF7F8C9D)
    }

    /** Typography (custom geometric + monospace telemetry) */
    object Type {
        val Display = sp(32f)
        val Headline = sp(24f)
        val Title = sp(18f)
        val Body = sp(16f)
        val Caption = sp(12f)
        val Mono = sp(14f)
    }

    /** Spacing 4dp grid */
    object Spacing {
        val Xs = 4.dp
        val Sm = 8.dp
        val Md = 16.dp
        val Lg = 24.dp
        val Xl = 32.dp
        val Xxl = 48.dp
    }

    object Shape {
        val CornerSm = 8.dp
        val CornerMd = 12.dp
        val CornerLg = 16.dp
        val CornerFull = 9999.dp
    }

    object Motion {
        val FastMs = 150L
        val NormalMs = 280L
        val CinematicMs = 520L
    }
}
