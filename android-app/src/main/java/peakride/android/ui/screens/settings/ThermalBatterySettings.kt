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
fun ThermalBatterySettings(modifier: Modifier = Modifier) {
    val thermalProt by remember { mutableStateOf(true) }
    val adaptiveThermal by remember { mutableStateOf(true) }
    val batteryAware by remember { mutableStateOf(true) }
    val coolerMode by remember { mutableStateOf(false) }
    Column(modifier = modifier.fillMaxSize().padding(24.dp)) {
        Text("THERMAL & BATTERY", style = MaterialTheme.typography.headlineSmall.copy(color = Color.AccentPrimary, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold))
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        SettingRow("Thermal Protection", "Never disabled; hardware safety first", thermalProt) { thermalProt = it }
        SettingRow("Adaptive Thermal Control", "Reduces workload under heat", adaptiveThermal) { adaptiveThermal = it }
        SettingRow("Battery-aware Optimization", "Reduces load when charging hot", batteryAware) { batteryAware = it }
        SettingRow("Cooler Mode", "OFF by default; exploits real headroom only", coolerMode) { coolerMode = it }
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        Text("Cooler Mode: OFF. Never overrides hardware thermal protection.", style = MaterialTheme.typography.bodySmall.copy(color = Color.TextSecondary))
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
