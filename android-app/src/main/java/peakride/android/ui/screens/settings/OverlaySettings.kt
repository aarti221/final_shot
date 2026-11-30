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
fun OverlaySettings(modifier: Modifier = Modifier) {
    val overlay by remember { mutableStateOf(true) }
    val fps by remember { mutableStateOf(true) }
    val frametime by remember { mutableStateOf(true) }
    val cpu by remember { mutableStateOf(true) }
    val gpu by remember { mutableStateOf(true) }
    val ram by remember { mutableStateOf(true) }
    Column(modifier = modifier.fillMaxSize().padding(24.dp)) {
        Text("OVERLAY", style = MaterialTheme.typography.headlineSmall.copy(color = Color.AccentPrimary, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold))
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        SettingRow("Gaming Overlay", "Lightweight HUD during gameplay", overlay) { overlay = it }
        SettingRow("FPS", "Show frame rate", fps) { fps = it }
        SettingRow("Frame Time", "Show per-frame ms", frametime) { frametime = it }
        SettingRow("CPU", "Show CPU utilization", cpu) { cpu = it }
        SettingRow("GPU", "Show GPU utilization", gpu) { gpu = it }
        SettingRow("RAM", "Show RAM pressure", ram) { ram = it }
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        Text("Position · Size · Opacity · Glass Style — configurable per metric.", style = MaterialTheme.typography.bodySmall.copy(color = Color.TextSecondary))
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
