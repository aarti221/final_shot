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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import peakride.core.capabilities.DevicePerformanceProfile
import peakride.android.engine.AdaptiveEngineAdapter
import peakride.android.ui.nav.NavDestination
import peakride.android.ui.theme.PeakGlassSurface
import peakride.android.ui.tokens.PeakTokens
import peakride.android.ui.tokens.PeakTokens.Color
import peakride.android.telemetry.LiveMetrics
import peakride.core.telemetry.TelemetrySnapshot
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Circle
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.unit.sp

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    profile: DevicePerformanceProfile? = null,
    engine: AdaptiveEngineAdapter? = null
) {
    val telemetry = LiveMetrics.state.value
    Column(modifier = modifier.fillMaxSize().padding(16.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("PEAKRIDE", style = MaterialTheme.typography.headlineMedium.copy(
                fontSize = PeakTokens.Type.Headline, color = Color.AccentPrimary, fontWeight = FontWeight.ExtraBold
            ))
            val state = if (engine != null) "Adaptive: ready" else "Adaptive: unavailable"
            Text(state, style = MaterialTheme.typography.bodySmall.copy(
                color = Color.Success
            ))
        }

        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))

        PeakPerformanceCore(telemetry)

        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))

        PeakCurrentGameCard(LiveMetrics.gameState.value)

        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))

        PeakLiveMetricsCard(telemetry)

        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))

        PeakAdvisorCard()

        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))

        PeakQuickActions()
    }
}

@Composable
private fun PeakPerformanceCore(telemetry: TelemetrySnapshot) {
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
            Text(text = "\u2014", style = MaterialTheme.typography.displayLarge.copy(
                fontSize = PeakTokens.Type.Display, color = Color.TextPrimary, fontWeight = FontWeight.ExtraBold
            ))
            Text(text = "PEAK PERFORMANCE", style = MaterialTheme.typography.bodySmall.copy(
                color = Color.TextSecondary
            ))
            Row(
                modifier = Modifier.padding(top = PeakTokens.Spacing.Sm),
                horizontalArrangement = Arrangement.Center
            ) {
                MetricChip("FPS", NA)
                MetricChip("TEMP", telemetry.batteryTempC.celsius())
                MetricChip("BATTERY", telemetry.batteryPercent.percent())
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
private fun PeakCurrentGameCard(game: peakride.core.games.GameProfile?) {
    val context = androidx.compose.ui.platform.LocalContext.current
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
                Text(
                    text = game?.name ?: "No game detected",
                    style = MaterialTheme.typography.titleMedium.copy(color = Color.TextPrimary)
                )
                Text(
                    text = if (game != null) {
                        "${game.packageOrExecutable} · foreground right now"
                    } else {
                        "Usage Access not granted, or the foreground app is not a game."
                    },
                    style = MaterialTheme.typography.bodySmall.copy(color = Color.TextSecondary)
                )
            }
            Button(
                enabled = game != null,
                onClick = {
                    val pkg = game?.packageOrExecutable
                    if (pkg != null) {
                        val launch = context.packageManager.getLaunchIntentForPackage(pkg)
                        if (launch != null) {
                            runCatching { context.startActivity(launch) }
                        }
                    }
                }
            ) {
                Text(text = "OPEN GAME")
            }
        }
    }
}

@Composable
private fun PeakLiveMetricsCard(telemetry: TelemetrySnapshot) {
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
                MetricRow("FPS", NA)
                MetricRow("FRAME TIME", NA)
                MetricRow("GPU", NA)
                MetricRow("CPU", telemetry.cpuUtilPercent.percent())
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                MetricRow("RAM", telemetry.ramUsedPercent())
                MetricRow("BATTERY", telemetry.batteryTempC.celsius())
                MetricRow("PING", NA)
                MetricRow("REFRESH", telemetry.refreshRateHz.hertz())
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
            Text(text = "No session analysed yet", style = MaterialTheme.typography.bodyMedium.copy(
                color = Color.TextPrimary
            ))
            Spacer(modifier = Modifier.height(PeakTokens.Spacing.Sm))
            Text(text = "Bottleneck advice appears after a measured gaming session supplies real frame-time data.", style = MaterialTheme.typography.bodySmall.copy(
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
