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
import androidx.compose.ui.unit.dp
import peakride.android.ui.tokens.PeakTokens
import peakride.android.ui.tokens.PeakTokens.Color
import peakride.core.capabilities.Capability
import peakride.core.entitlement.CapabilityState
import peakride.core.capabilities.DevicePerformanceProfile
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Circle
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.DrawScope
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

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
        CapabilityState.REQUIRE_SHIZUKU, CapabilityState.REQUIRE_ROOT, CapabilityState.REQUIRES_PERMISSION, CapabilityState.REQUIRES_ADMIN -> Color.TextSecondary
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
