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
import androidx.compose.ui.unit.dp
import peakride.android.ui.tokens.PeakTokens
import peakride.android.ui.tokens.PeakTokens.Color
import peakride.core.report.SessionReport
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
fun SessionReportsScreen(modifier: Modifier = Modifier, reports: List<SessionReport> = emptyList(), onOpen: (SessionReport) -> Unit = {}) {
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
                ReportCard(report, onOpen)
            }
        }
    }
}

@Composable
private fun ReportCard(report: SessionReport, onOpen: (SessionReport) -> Unit = {}) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween
    ) {
        Column {
            Text(text = report.gameName ?: "Unknown Game", style = MaterialTheme.typography.bodyMedium.copy(color = Color.TextPrimary))
            Text(text = "${report.durationMs / 1000 / 60}m · Score ${report.performanceScore}", style = MaterialTheme.typography.bodySmall.copy(color = Color.TextSecondary))
        }
        androidx.compose.material3.TextButton(onClick = { onOpen(report) }) {
            Text(text = "VIEW")
        }
    }
}
