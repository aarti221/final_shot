package peakride.android.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import peakride.android.ui.components.PeakChart
import peakride.android.ui.theme.PeakTokens
import peakride.android.ui.theme.PeakTokens.Color
import peakride.core.report.SessionReport

@Composable
fun FullSessionReport(modifier: Modifier = Modifier, report: SessionReport? = null) {
    val r = report
    Column(modifier = modifier.fillMaxSize().padding(16.dp)) {
        Text("SESSION REPORT", style = MaterialTheme.typography.headlineSmall.copy(
            color = Color.AccentPrimary, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
        ))
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        if (r == null) {
            Text("No session data yet.", style = MaterialTheme.typography.bodyMedium.copy(color = Color.TextSecondary))
        } else {
            Text(text = r.gameName ?: "Unknown Game", style = MaterialTheme.typography.titleLarge.copy(color = Color.TextPrimary))
            Text(text = "Duration: ${r.durationMs / 1000 / 60}m  ·  Score: ${r.performanceScore}", style = MaterialTheme.typography.bodyMedium.copy(color = Color.TextSecondary))
            Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
            // FPS stability chart (mock points from report if available)
            PeakChart(title = "FPS Timeline", points = emptyList())
            Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
            Metric("Average FPS", r.averageFps?.toString() ?: "Unavailable")
            Metric("Median FPS", r.medianFps?.toString() ?: "Unavailable")
            Metric("1% Low", r.onePercentLow?.toString() ?: "Unavailable")
            Metric("0.1% Low", r.pointOnePercentLow?.toString() ?: "Unavailable")
            Metric("Min FPS", r.minFps?.toString() ?: "Unavailable")
            Metric("Peak Temp", "${r.peakTempC?.toString() ?: "Unavailable"}°C")
            Metric("Battery Used", "${r.batteryConsumedPercent?.toString() ?: "Unavailable"}%")
            Metric("Primary Bottleneck", r.primaryBottleneck)
            Metric("Confidence", "${r.confidencePercent}%")
            Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
            Text(text = "Advisor: ${r.optimizationActions.joinToString(", ")}", style = MaterialTheme.typography.bodySmall.copy(color = Color.TextSecondary))
            Spacer(modifier = Modifier.height(PeakTokens.Spacing.Sm))
            Text(text = "Rolled back: ${r.rolledBackActions.joinToString(", ").ifEmpty { "None" }}", style = MaterialTheme.typography.bodySmall.copy(color = Color.TextSecondary))
        }
    }
}

@Composable
private fun Metric(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = androidx.compose.foundation.layout.Alignment.CenterVertically,
        horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween
    ) {
        Text(text = label, style = MaterialTheme.typography.bodyMedium.copy(color = Color.TextSecondary))
        Text(text = value, style = MaterialTheme.typography.bodyMedium.copy(color = Color.TextPrimary, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold))
    }
}
