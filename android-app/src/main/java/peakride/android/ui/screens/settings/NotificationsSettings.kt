package peakride.android.ui.screens.settings

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import peakride.android.ui.theme.PeakTokens
import peakride.android.ui.theme.PeakTokens.Color

@Composable
fun NotificationsSettings(modifier: Modifier = Modifier) {
    val perf by remember { mutableStateOf(true) }
    val thermal by remember { mutableStateOf(true) }
    val session by remember { mutableStateOf(true) }
    val opt by remember { mutableStateOf(true) }
    val net by remember { mutableStateOf(true) }
    Column(modifier = modifier.fillMaxSize().padding(24.dp)) {
        Text("NOTIFICATIONS", style = MaterialTheme.typography.headlineSmall.copy(color = Color.AccentPrimary, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold))
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        SettingRow("Performance alerts", "FPS/bottleneck notifications", perf) { perf = it }
        SettingRow("Thermal alerts", "Overheat warnings", thermal) { thermal = it }
        SettingRow("Session complete", "Post-game summary", session) { session = it }
        SettingRow("Optimization notifications", "Applied/rolled-back actions", opt) { opt = it }
        SettingRow("Network alerts", "Ping spike / packet loss", net) { net = it }
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        Text("Independently configurable. No notification spam.", style = MaterialTheme.typography.bodySmall.copy(color = Color.TextSecondary))
    }
}

@Composable
private fun SettingRow(title: String, desc: String, checked: Boolean, onChecked: (Boolean) -> Unit) {
    androidx.compose.foundation.layout.Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = androidx.compose.foundation.layout.Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(text = title, style = MaterialTheme.typography.bodyMedium.copy(color = Color.TextPrimary))
            Text(text = desc, style = MaterialTheme.typography.bodySmall.copy(color = Color.TextSecondary))
        }
        androidx.compose.material3.Switch(checked = checked, onCheckedChange = onChecked)
    }
}
