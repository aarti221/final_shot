package peakride.android.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import peakride.android.ui.components.PeakChart
import peakride.android.ui.theme.PeakTokens
import peakride.android.ui.theme.PeakTokens.Color

@Composable
fun PerformanceScreen(modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxSize().padding(16.dp)) {
        Text("PERFORMANCE", style = MaterialTheme.typography.headlineSmall.copy(
            color = Color.AccentPrimary, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
        ))
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        Text("LIVE · SESSION · DEVICE", style = MaterialTheme.typography.bodyMedium.copy(color = Color.TextSecondary))
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        PeakChart(title = "FPS Timeline", points = listOf(60f, 59f, 60f, 58f, 59f, 60f, 57f, 59f, 60f))
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        Text("CPU · GPU · RAM · Temperature · Battery · Network · Refresh rate", style = MaterialTheme.typography.bodySmall.copy(color = Color.TextMuted))
    }
}
