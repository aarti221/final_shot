package peakride.android.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import peakride.core.capabilities.DevicePerformanceProfile
import peakride.engine.adaptive.AdaptiveEngineAdapter
import peakride.android.ui.nav.NavDestination
import peakride.android.ui.theme.PeakGlassSurface
import peakride.android.ui.theme.PeakTokens
import peakride.android.ui.theme.PeakTokens.Color

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    profile: DevicePerformanceProfile? = null,
    engine: AdaptiveEngineAdapter? = null
) {
    Column(modifier = modifier.fillMaxSize().padding(16.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("PEAKRIDE", style = MaterialTheme.typography.headlineMedium.copy(
                fontSize = PeakTokens.Type.Headline, color = Color.AccentPrimary, fontWeight = FontWeight.ExtraBold
            ))
            val state = if (engine != null) "● Adaptive Active" else "● Adaptive Standby"
            Text(state, style = MaterialTheme.typography.bodySmall.copy(
                color = Color.Success
            ))
        }

        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))

        PeakPerformanceCore(score = profile?.let { 92 } ?: 0)

        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))

        PeakCurrentGameCard()

        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))

        PeakLiveMetricsCard()

        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))

        PeakAdvisorCard()

        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))

        PeakQuickActions()
    }
}

@Composable
private fun PeakPerformanceCore(score: Int) {
    PeakGlassSurface(
        modifier = Modifier.fillMaxWidth().height(220.dp).padding(20.dp),
        tint = Color.SurfaceBright,
        border = Color.GlassBorder
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(text = score.toString(), style = MaterialTheme.typography.displayLarge.copy(
                fontSize = PeakTokens.Type.Display, color = Color.TextPrimary, fontWeight = FontWeight.ExtraBold
            ))
            Text(text = "PEAK PERFORMANCE", style = MaterialTheme.typography.bodySmall.copy(
                color = Color.TextSecondary
            ))
            Row(
                modifier = Modifier.padding(top = PeakTokens.Spacing.Sm),
                horizontalArrangement = Arrangement.Center
            ) {
                MetricChip("FPS", "60")
                MetricChip("TEMP", "38°C")
                MetricChip("STATE", "STABLE")
            }
        }
    }
}

@Composable
private fun MetricChip(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = label, style = MaterialTheme.typography.bodySmall.copy(
            color = Color.TextMuted, fontSize = PeakTokens.Type.Caption
        ))
        Text(text = value, style = MaterialTheme.typography.bodySmall.copy(
            color = Color.AccentPrimary, fontWeight = FontWeight.Bold
        ))
    }
}

@Composable
private fun PeakCurrentGameCard() {
    PeakGlassSurface(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        tint = Color.SurfaceGlassLight,
        border = Color.GlassBorder
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(text = "CURRENT GAME", style = MaterialTheme.typography.bodySmall.copy(
                    color = Color.TextMuted, fontSize = PeakTokens.Type.Caption
                ))
                Text(text = "Free Fire", style = MaterialTheme.typography.titleMedium.copy(
                    color = Color.TextPrimary
                ))
                Text(text = "60 FPS Target · Adaptive: Active · 38°C", style = MaterialTheme.typography.bodySmall.copy(
                    color = Color.TextSecondary
                ))
            }
            Button(onClick = { /* open game */ }) {
                Text(text = "OPEN GAME")
            }
        }
    }
}

@Composable
private fun PeakLiveMetricsCard() {
    PeakGlassSurface(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        tint = Color.SurfaceBright,
        border = Color.GlassBorder
    ) {
        Column {
            Text(text = "LIVE METRICS", style = MaterialTheme.typography.bodySmall.copy(
                color = Color.TextMuted, fontSize = PeakTokens.Type.Caption
            ))
            Spacer(modifier = Modifier.height(PeakTokens.Spacing.Sm))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                MetricRow("FPS", "60")
                MetricRow("FRAME TIME", "16.7 ms")
                MetricRow("GPU", "68%")
                MetricRow("CPU", "42%")
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                MetricRow("RAM", "61%")
                MetricRow("TEMP", "38°C")
                MetricRow("PING", "24 ms")
                MetricRow("REFRESH", "120 Hz")
            }
        }
    }
}

@Composable
private fun MetricRow(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = label, style = MaterialTheme.typography.bodySmall.copy(
            color = Color.TextMuted, fontSize = PeakTokens.Type.Caption
        ))
        Text(text = value, style = MaterialTheme.typography.bodyMedium.copy(
            color = Color.TextPrimary, fontWeight = FontWeight.Bold
        ))
    }
}

@Composable
private fun PeakAdvisorCard() {
    PeakGlassSurface(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        tint = Color.SurfaceGlassLight,
        border = Color.GlassBorder
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "PERFORMANCE ADVISOR", style = MaterialTheme.typography.bodySmall.copy(
                color = Color.TextMuted, fontSize = PeakTokens.Type.Caption
            ))
            Text(text = "GPU is currently your primary bottleneck. Confidence: 86%", style = MaterialTheme.typography.bodyMedium.copy(
                color = Color.TextPrimary
            ))
            Spacer(modifier = Modifier.height(PeakTokens.Spacing.Sm))
            Text(text = "Suggested: reduce GPU-heavy workload or enable adaptive rendering where supported.", style = MaterialTheme.typography.bodySmall.copy(
                color = Color.TextSecondary
            ))
            Button(onClick = { /* view details */ }) {
                Text(text = "VIEW DETAILS")
            }
        }
    }
}

@Composable
private fun PeakQuickActions() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        QuickAction("Launch Game", true)
        QuickAction("Game Library", false)
        QuickAction("Start Diagnostics", false)
        QuickAction("Session History", false)
    }
}

@Composable
private fun QuickAction(label: String, primary: Boolean) {
    Button(
        onClick = { /* action */ },
        colors = if (primary) androidx.compose.material3.ButtonDefaults.buttonColors(containerColor = Color.AccentPrimary)
        else androidx.compose.material3.ButtonDefaults.outlinedButtonColors()
    ) {
        Text(text = label)
    }
}
