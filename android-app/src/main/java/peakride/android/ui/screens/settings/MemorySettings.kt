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
fun MemorySettings(modifier: Modifier = Modifier) {
    val adaptiveMem by remember { mutableStateOf(true) }
    val pressureMon by remember { mutableStateOf(true) }
    val bgMgmt by remember { mutableStateOf(true) }
    val gamePriority by remember { mutableStateOf(true) }
    Column(modifier = modifier.fillMaxSize().padding(24.dp)) {
        Text("MEMORY", style = MaterialTheme.typography.headlineSmall.copy(color = Color.AccentPrimary, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold))
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        SettingRow("Adaptive Memory Management", "Physical RAM vs zRAM vs storage", adaptiveMem) { adaptiveMem = it }
        SettingRow("Memory Pressure Monitoring", "Reclaim only when useful", pressureMon) { pressureMon = it }
        SettingRow("Background Workload Management", "Protect important services", bgMgmt) { bgMgmt = it }
        SettingRow("Game Memory Priority", "Prioritize foreground game", gamePriority) { gamePriority = it }
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        Text("Virtual memory/storage is not equivalent to physical RAM. No fake RAM numbers.", style = MaterialTheme.typography.bodySmall.copy(color = Color.TextSecondary))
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
