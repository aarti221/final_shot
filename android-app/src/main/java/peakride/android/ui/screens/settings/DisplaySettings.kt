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
fun DisplaySettings(modifier: Modifier = Modifier) {
    val smoothness by remember { mutableStateOf(true) }
    val adaptiveRefresh by remember { mutableStateOf(true) }
    val adaptiveRendering by remember { mutableStateOf(true) }
    val touchResp by remember { mutableStateOf(true) }
    val framePacing by remember { mutableStateOf(true) }
    val animationOpt by remember { mutableStateOf(true) }
    Column(modifier = modifier.fillMaxSize().padding(24.dp)) {
        Text("DISPLAY & SMOOTHNESS", style = MaterialTheme.typography.headlineSmall.copy(color = Color.AccentPrimary, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold))
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        SettingRow("Smoothness Engine", "Predictable frame pacing & input latency", smoothness) { smoothness = it }
        SettingRow("Adaptive Refresh Rate", "Only supported rates; hysteresis applied", adaptiveRefresh) { adaptiveRefresh = it }
        SettingRow("Adaptive Rendering", "Workload-aware resolution where APIs permit", adaptiveRendering) { adaptiveRendering = it }
        SettingRow("Touch Responsiveness", "Prioritize input during touch-heavy gameplay", touchResp) { touchResp = it }
        SettingRow("Frame Pacing Optimization", "Stabilize frame-time variance", framePacing) { framePacing = it }
        SettingRow("Animation Optimization", "Reduce unnecessary animation work", animationOpt) { animationOpt = it }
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
        Switch(checked = checked, onCheckedChange = onChecked)
    }
}
