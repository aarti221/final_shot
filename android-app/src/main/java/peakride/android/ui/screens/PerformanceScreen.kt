package peakride.android.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import peakride.android.ui.design.DiagnosticModule
import peakride.android.ui.design.PeakBackground
import peakride.android.ui.design.PeakRideHeader
import peakride.android.ui.design.PeakStatus
import peakride.android.ui.design.StatusIndicator
import peakride.android.ui.design.StatusPill
import peakride.android.ui.components.PeakChart
import peakride.android.telemetry.LiveMetrics
import peakride.android.ui.tokens.PeakTokens
import peakride.android.ui.tokens.PeakTokens.Color
import peakride.core.thermal.ThermalEngine
import peakride.core.performance.BottleneckAnalyzer

/**
 * Futuristic device diagnostics. Only real detected data is shown; everything unavailable
 * stays "Unavailable". No invented measurements, no fake performance score.
 */
@Composable
fun PerformanceScreen(modifier: Modifier = Modifier) {
    val t = LiveMetrics.state.value
    val thermal = t.thermalSeverity?.let {
        ThermalEngine.classify(null, null, null, null, false, it).name.replace('_', ' ')
    } ?: NA
    val assessment = BottleneckAnalyzer.analyze(t)

    Box(modifier = modifier.fillMaxSize()) {
        PeakBackground()
        Column(
            modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp)
        ) {
            PeakRideHeader(
                status = if (t.frameDataAvailable || t.cpuUtilPercent != null) PeakStatus.ACTIVE else PeakStatus.IDLE,
                statusLabel = if (t.frameDataAvailable || t.cpuUtilPercent != null) "SYSTEM SCAN · LIVE" else "SYSTEM SCAN · IDLE"
            )
            Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))

            Text(
                text = "SYSTEM SCAN",
                style = MaterialTheme.typography.bodySmall.copy(
                    fontSize = PeakTokens.Type.Caption,
                    color = Color.TextMuted,
                    letterSpacing = 2.sp
                )
            )
            Spacer(modifier = Modifier.height(PeakTokens.Spacing.Sm))
            StatusPill(
                status = PeakStatus.ANALYZING,
                label = "SYSTEM SCAN IN PROGRESS"
            )
            Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))

            // Empty until a measured session supplies real samples; never pre-filled with fake points.
            PeakChart(title = "FPS Timeline (measured session)", points = emptyList())
            Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))

            Text(
                text = "DEVICE PERFORMANCE",
                style = MaterialTheme.typography.bodySmall.copy(
                    fontSize = PeakTokens.Type.Caption,
                    color = Color.TextMuted,
                    letterSpacing = 2.sp
                )
            )
            Spacer(modifier = Modifier.height(PeakTokens.Spacing.Sm))
            DiagnosticModule(name = "CPU", value = t.cpuUtilPercent.percent(), status = statusOf(t.cpuUtilPercent != null), modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(PeakTokens.Spacing.Sm))
            DiagnosticModule(name = "GPU", value = t.gpuUtilPercent.percent(), status = statusOf(t.gpuUtilPercent != null), modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(PeakTokens.Spacing.Sm))
            DiagnosticModule(name = "RAM", value = t.ramUsedPercent(), status = statusOf(t.ramTotalBytes != null && t.ramUsedBytes != null), modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(PeakTokens.Spacing.Sm))
            DiagnosticModule(name = "THERMAL", value = thermal, status = statusOf(t.thermalSeverity != null), modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(PeakTokens.Spacing.Sm))
            DiagnosticModule(name = "BATTERY", value = t.batteryPercent.percent(), status = statusOf(t.batteryPercent != null), modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(PeakTokens.Spacing.Sm))
            DiagnosticModule(name = "STORAGE", value = t.storageIoBytesPerSec?.toString() ?: NA, status = statusOf(t.storageIoBytesPerSec != null), modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(PeakTokens.Spacing.Sm))
            DiagnosticModule(name = "DISPLAY", value = t.refreshRateHz.hertz(), status = statusOf(t.refreshRateHz != null), modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(PeakTokens.Spacing.Sm))
            DiagnosticModule(name = "NETWORK", value = t.pingMs.milliseconds(), status = statusOf(t.pingMs != null), modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(PeakTokens.Spacing.Sm))
            DiagnosticModule(name = "CHARGING", value = t.charging?.let { if (it) "Yes" else "No" } ?: NA, status = statusOf(t.charging != null), modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))

            // Original rows retained.
            Text(
                text = "LIVE · SESSION · DEVICE",
                style = MaterialTheme.typography.bodySmall.copy(
                    fontSize = PeakTokens.Type.Caption,
                    color = Color.TextMuted
                )
            )
            Spacer(modifier = Modifier.height(PeakTokens.Spacing.Sm))
            DeviceRow("CPU", t.cpuUtilPercent.percent())
            DeviceRow("RAM", t.ramUsedPercent())
            DeviceRow("Battery", t.batteryPercent.percent())
            DeviceRow("Battery temp", t.batteryTempC.celsius())
            DeviceRow("Thermal status", thermal)
            DeviceRow("Refresh rate", t.refreshRateHz.hertz())
            DeviceRow("Charging", t.charging?.let { if (it) "Yes" else "No" } ?: NA)
            Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))

            Text("FRAME TIMING", style = MaterialTheme.typography.bodySmall.copy(fontSize = PeakTokens.Type.Caption, color = Color.AccentPrimary))
            Spacer(modifier = Modifier.height(PeakTokens.Spacing.Sm))
            DeviceRow("Average FPS", t.fps.fps())
            DeviceRow("Frame time", t.frameTimeMs.milliseconds())
            DeviceRow("1% low frame", t.frameP1LowMs.milliseconds())
            DeviceRow("0.1% low frame", t.frameP01LowMs.milliseconds())
            DeviceRow("Stutters", t.frameStutterCount?.toString() ?: NA)
            Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))

            Text(
                if (t.frameDataAvailable) {
                    "Frame timing is read from dumpsys gfxinfo via Shizuku while a detected game is in the foreground."
                } else {
                    "Frame timing needs Shizuku permission and a detected foreground game. Without them it stays Unavailable — no estimates are shown."
                },
                style = MaterialTheme.typography.bodySmall.copy(color = Color.TextMuted)
            )
            Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))

            // Peak Performance Score: honest; requires real measured data.
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.SurfaceGraphite, RoundedCornerShape(PeakTokens.Shape.CornerMd))
                    .border(1.dp, Color.GlassBorder, RoundedCornerShape(PeakTokens.Shape.CornerMd))
                    .padding(16.dp)
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "PEAK PERFORMANCE SCORE",
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontSize = PeakTokens.Type.Caption,
                            color = Color.TextMuted,
                            letterSpacing = 2.sp
                        )
                    )
                    Spacer(modifier = Modifier.size(8.dp))
                    Text(
                        text = NA,
                        style = MaterialTheme.typography.titleLarge.copy(color = Color.TextPrimary, fontWeight = androidx.compose.ui.text.font.FontWeight.ExtraBold)
                    )
                    Spacer(modifier = Modifier.size(4.dp))
                    Text(
                        text = "Score requires measured session data; nothing is estimated.",
                        style = MaterialTheme.typography.bodySmall.copy(fontSize = PeakTokens.Type.Caption, color = Color.TextMuted)
                    )
                }
            }
            Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))

            // Performance advisor summary (real assessment).
            Text(
                text = "PEAKRIDE INTELLIGENCE",
                style = MaterialTheme.typography.bodySmall.copy(fontSize = PeakTokens.Type.Caption, color = Color.TextMuted, letterSpacing = 2.sp)
            )
            Spacer(modifier = Modifier.height(PeakTokens.Spacing.Sm))
            DeviceRow("Bottleneck", assessment.bottleneck.name.replace('_', ' '))
            DeviceRow("Confidence", "${assessment.confidencePercent}%")
            if (assessment.evidence.isNotEmpty()) {
                DeviceRow("Evidence", assessment.evidence.joinToString(" · "))
            }
        }
    }
}

private fun statusOf(hasData: Boolean): PeakStatus =
    if (hasData) PeakStatus.ACTIVE else PeakStatus.IDLE

@Composable
private fun DeviceRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween
    ) {
        Text(text = label, style = MaterialTheme.typography.bodySmall.copy(color = Color.TextSecondary))
        Text(text = value, style = MaterialTheme.typography.bodySmall.copy(color = Color.TextPrimary, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold))
    }
}
