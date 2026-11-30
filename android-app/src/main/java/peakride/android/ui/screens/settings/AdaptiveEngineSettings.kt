package peakride.android.ui.screens.settings

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import peakride.android.ui.theme.PeakTokens
import peakride.android.ui.theme.PeakTokens.Color

@Composable
fun AdaptiveEngineSettings(modifier: Modifier = Modifier) {
    val adaptive by remember { mutableStateOf(true) }
    val autoOpt by remember { mutableStateOf(true) }
    val rollback by remember { mutableStateOf(true) }
    val learning by remember { mutableStateOf(true) }
    val sustainable by remember { mutableStateOf(true) }
    Column(modifier = modifier.fillMaxSize().padding(24.dp)) {
        Text("ADAPTIVE ENGINE", style = MaterialTheme.typography.headlineSmall.copy(color = Color.AccentPrimary, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold))
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        SettingRow("Adaptive Engine", "Continuous measure→optimize→learn loop", adaptive) { adaptive = it }
        SettingRow("Automatic bottleneck detection", "Detects GPU/CPU/thermal/etc. with confidence", autoOpt) { autoOpt = it }
        SettingRow("Automatic optimization", "Applies safe supported stack transactionally", rollback) { rollback = it }
        SettingRow("Automatic rollback", "Reverts harmful or ineffective changes", rollback) { rollback = it }
        SettingRow("Learning", "Remembers what works per game+device+conditions", learning) { learning = it }
        SettingRow("Sustainable performance priority", "Stable 90 FPS > unstable 120 FPS", sustainable) { sustainable = it }
    }
}

@Composable
private fun SettingRow(title: String, desc: String, checked: Boolean, onChecked: (Boolean) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(text = title, style = MaterialTheme.typography.bodyMedium.copy(color = Color.TextPrimary))
            Text(text = desc, style = MaterialTheme.typography.bodySmall.copy(color = Color.TextSecondary))
        }
        Switch(checked = checked, onCheckedChange = onChecked)
    }
}
