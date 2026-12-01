package peakride.android.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import peakride.android.ui.components.PeakChart
import peakride.android.telemetry.LiveMetrics
import peakride.android.ui.tokens.PeakTokens
import peakride.android.ui.tokens.PeakTokens.Color
import peakride.core.thermal.ThermalEngine
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Circle
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@Composable
fun PerformanceScreen(modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxSize().padding(16.dp)) {
        Text("PERFORMANCE", style = MaterialTheme.typography.headlineSmall.copy(
            color = Color.AccentPrimary, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
        ))
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        Text("LIVE · SESSION · DEVICE", style = MaterialTheme.typography.bodyMedium.copy(color = Color.TextSecondary))
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        // Empty until a measured session supplies real samples; never pre-filled with fake points.
        PeakChart(title = "FPS Timeline (measured session)", points = emptyList())
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        val t = LiveMetrics.state.value
        Column(verticalArrangement = Arrangement.spacedBy(PeakTokens.Spacing.Sm)) {
            DeviceRow("CPU", t.cpuUtilPercent.percent())
            DeviceRow("RAM", t.ramUsedPercent())
            DeviceRow("Battery", t.batteryPercent.percent())
            DeviceRow("Battery temp", t.batteryTempC.celsius())
            DeviceRow("Thermal status", t.thermalSeverity?.let {
                ThermalEngine.classify(null, null, null, null, false, it).name.replace('_', ' ')
            } ?: NA)
            DeviceRow("Refresh rate", t.refreshRateHz.hertz())
            DeviceRow("Charging", t.charging?.let { if (it) "Yes" else "No" } ?: NA)
        }
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        Text("FRAME TIMING", style = MaterialTheme.typography.bodySmall.copy(color = Color.AccentPrimary))
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Sm))
        Column(verticalArrangement = Arrangement.spacedBy(PeakTokens.Spacing.Sm)) {
            DeviceRow("Average FPS", t.fps.fps())
            DeviceRow("Frame time", t.frameTimeMs.milliseconds())
            DeviceRow("1% low frame", t.frameP1LowMs.milliseconds())
            DeviceRow("0.1% low frame", t.frameP01LowMs.milliseconds())
            DeviceRow("Stutters", t.frameStutterCount?.toString() ?: NA)
        }
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        Text(
            if (t.frameDataAvailable) {
                "Frame timing is read from dumpsys gfxinfo via Shizuku while a detected game is in the foreground."
            } else {
                "Frame timing needs Shizuku permission and a detected foreground game. Without them it stays Unavailable — no estimates are shown."
            },
            style = MaterialTheme.typography.bodySmall.copy(color = Color.TextMuted)
        )
    }
}

@Composable
private fun DeviceRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, style = MaterialTheme.typography.bodySmall.copy(color = Color.TextSecondary))
        Text(text = value, style = MaterialTheme.typography.bodySmall.copy(color = Color.TextPrimary, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold))
    }
}
