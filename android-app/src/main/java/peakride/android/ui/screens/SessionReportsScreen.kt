package peakride.android.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import peakride.android.ui.theme.PeakTokens
import peakride.android.ui.theme.PeakTokens.Color
import peakride.core.report.SessionReport

@Composable
fun SessionReportsScreen(modifier: Modifier = Modifier, reports: List<SessionReport> = emptyList()) {
    Column(modifier = modifier.fillMaxSize().padding(24.dp)) {
        Text("SESSION REPORTS", style = MaterialTheme.typography.headlineSmall.copy(
            color = Color.AccentPrimary, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
        ))
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        if (reports.isEmpty()) {
            Text("No game sessions yet.", style = MaterialTheme.typography.bodyMedium.copy(color = Color.TextSecondary))
            Spacer(modifier = Modifier.height(PeakTokens.Spacing.Md))
            Text("Launch a game to start collecting performance history.", style = MaterialTheme.typography.bodySmall.copy(color = Color.TextMuted))
        } else {
            reports.forEach { report ->
                ReportCard(report)
            }
        }
    }
}

@Composable
private fun ReportCard(report: SessionReport) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        verticalAlignment = androidx.compose.foundation.layout.Alignment.CenterVertically,
        horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween
    ) {
        Column {
            Text(text = report.gameName ?: "Unknown Game", style = MaterialTheme.typography.bodyMedium.copy(color = Color.TextPrimary))
            Text(text = "${report.durationMs / 1000 / 60}m · Score ${report.performanceScore}", style = MaterialTheme.typography.bodySmall.copy(color = Color.TextSecondary))
        }
        androidx.compose.material3.TextButton(onClick = { /* open full report */ }) {
            Text(text = "VIEW")
        }
    }
}
