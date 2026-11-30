package peakride.android.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import peakride.android.ui.theme.PeakTokens
import peakride.android.ui.theme.PeakTokens.Color
import peakride.core.capabilities.Capability
import peakride.core.capabilities.CapabilityState
import peakride.core.capabilities.DevicePerformanceProfile

@Composable
fun CapabilityMatrixScreen(modifier: Modifier = Modifier, profile: DevicePerformanceProfile? = null) {
    val caps = profile?.capabilities ?: emptyList()
    Column(modifier = modifier.fillMaxSize().padding(24.dp)) {
        Text("CAPABILITY MATRIX", style = MaterialTheme.typography.headlineSmall.copy(
            color = Color.AccentPrimary, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
        ))
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        Text("What PeakRide can actually control on this device. Honest states only.", style = MaterialTheme.typography.bodySmall.copy(color = Color.TextSecondary))
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        caps.forEach { cap ->
            CapabilityRow(cap)
        }
        if (caps.isEmpty()) {
            Text("No capabilities detected yet.", style = MaterialTheme.typography.bodyMedium.copy(color = Color.TextSecondary))
        }
    }
}

@Composable
private fun CapabilityRow(cap: Capability) {
    val stateColor = when (cap.state) {
        CapabilityState.SUPPORTED -> Color.Success
        CapabilityState.LIMITED -> Color.Warning
        CapabilityState.UNAVAILABLE, CapabilityState.FAILED, CapabilityState.ROLLED_BACK -> Color.TextMuted
        CapabilityState.REQUIRES_SHIZUKU, CapabilityState.REQUIRES_ROOT, CapabilityState.REQUIRES_PERMISSION, CapabilityState.REQUIRES_ADMIN -> Color.TextSecondary
        CapabilityState.DEVICE_SPECIFIC, CapabilityState.OEM_SPECIFIC, CapabilityState.WINDOWS_ONLY -> Color.AccentPrimary
    }
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
        verticalAlignment = androidx.compose.foundation.layout.Alignment.CenterVertically,
        horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween
    ) {
        Column {
            Text(text = cap.name, style = MaterialTheme.typography.bodyMedium.copy(color = Color.TextPrimary))
            cap.reason?.let { reason ->
                Text(text = reason, style = MaterialTheme.typography.bodySmall.copy(color = Color.TextSecondary))
            }
        }
        Row {
            Text(text = cap.state.name, style = MaterialTheme.typography.bodySmall.copy(color = stateColor, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold))
            if (cap.requiredPermission != null) {
                androidx.compose.material3.TextButton(onClick = { /* open settings */ }) {
                    Text(text = "PERMISSION")
                }
            }
        }
    }
}
