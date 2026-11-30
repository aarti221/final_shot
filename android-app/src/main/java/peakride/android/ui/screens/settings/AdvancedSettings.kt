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

@Composable
fun AdvancedSettings(modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxSize().padding(24.dp)) {
        Text("ADVANCED", style = MaterialTheme.typography.headlineSmall.copy(color = Color.AccentPrimary, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold))
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        Text("Capability Matrix", style = MaterialTheme.typography.titleMedium.copy(color = Color.TextPrimary))
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Sm))
        Text("Refresh Rate · Adaptive Rendering · CPU Control · GPU Control · Shizuku · Root · Thermal Sensors", style = MaterialTheme.typography.bodySmall.copy(color = Color.TextSecondary))
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        Text("Debug Telemetry · Developer Overlay · Performance Logs · Simulation Mode · Optimization History · Experimental Features", style = MaterialTheme.typography.bodySmall.copy(color = Color.TextSecondary))
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        Text("Dangerous privileged operations are not exposed casually. Root/Shizuku remain optional.", style = MaterialTheme.typography.bodySmall.copy(color = Color.TextMuted))
    }
}
