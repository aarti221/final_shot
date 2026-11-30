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
import peakride.android.ui.theme.PeakTokens
import peakride.android.ui.theme.PeakTokens.Color
import peakride.core.simulation.SimulationEngine
import peakride.core.simulation.SimScenario

@Composable
fun SimulationModeScreen(modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxSize().padding(24.dp)) {
        Text("SIMULATION MODE", style = MaterialTheme.typography.headlineSmall.copy(
            color = Color.AccentPrimary, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
        ))
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        Text("Development/QA only. Synthetic conditions — never fakes real telemetry output.", style = MaterialTheme.typography.bodySmall.copy(color = Color.TextSecondary))
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        val scenarios = listOf(SimScenario.GPU_OVERLOAD, SimScenario.CPU_OVERLOAD, SimScenario.RAM_PRESSURE, SimScenario.THERMAL_THROTTLING, SimScenario.NETWORK_LATENCY, SimScenario.PACKET_LOSS, SimScenario.LOW_BATTERY)
        scenarios.forEach { s ->
            val snap = SimulationEngine.snapshot(s)
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = androidx.compose.foundation.layout.Alignment.CenterVertically,
                horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween
            ) {
                Text(text = s.name, style = MaterialTheme.typography.bodyMedium.copy(color = Color.TextPrimary))
                Text(text = "GPU ${(snap.gpuUtilPercent ?: 0f).toInt()}% · FPS ${(snap.fps ?: 0f).toInt()}", style = MaterialTheme.typography.bodySmall.copy(color = Color.TextSecondary))
            }
        }
    }
}
