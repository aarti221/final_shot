package peakride.android.ui.screens.settings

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
import peakride.android.ui.theme.PeakTokens
import peakride.android.ui.theme.PeakTokens.Color
import peakride.core.common.Version

@Composable
fun AboutSettings(modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxSize().padding(24.dp)) {
        Text("ABOUT", style = MaterialTheme.typography.headlineSmall.copy(color = Color.AccentPrimary, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold))
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        Text("PeakRide", style = MaterialTheme.typography.titleLarge.copy(color = Color.TextPrimary))
        Text("Version ${Version.NAME} · Build ${Version.PHASE}", style = MaterialTheme.typography.bodySmall.copy(color = Color.TextSecondary))
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        Text("Android support: 6.0 (API 23) → 17", style = MaterialTheme.typography.bodySmall.copy(color = Color.TextSecondary))
        Text("Windows support: Modern desktop", style = MaterialTheme.typography.bodySmall.copy(color = Color.TextSecondary))
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        Text("Open-source licenses · Privacy · Terms · Changelog · Diagnostics · Check for Updates", style = MaterialTheme.typography.bodySmall.copy(color = Color.TextSecondary))
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        Text("Proprietary — All Rights Reserved. No mod APKs.", style = MaterialTheme.typography.bodySmall.copy(color = Color.TextMuted))
    }
}
