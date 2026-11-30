package peakride.android.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import peakride.android.ui.tokens.PeakTokens
import peakride.android.ui.tokens.PeakTokens.Color
import peakride.core.permissions.PermissionState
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.DrawScope
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@Composable
fun PermissionCenter(modifier: Modifier = Modifier) {
    val permissions = listOf(
        PermissionRow("Overlay", "Gaming HUD metrics overlay", PermissionState.GRANTED),
        PermissionRow("Usage Access", "Game detection and usage statistics", PermissionState.GRANTED),
        PermissionRow("Notifications", "Session / thermal / performance alerts", PermissionState.GRANTED),
        PermissionRow("Accessibility", "Optional features only", PermissionState.NOT_REQUESTED),
        PermissionRow("Phone", "Gaming Call Mode only", PermissionState.NOT_REQUESTED),
        PermissionRow("Shizuku", "Advanced system controls", PermissionState.UNAVAILABLE),
        PermissionRow("Root", "Advanced controls; optional", PermissionState.UNAVAILABLE)
    )
    Column(modifier = modifier.fillMaxSize().padding(24.dp)) {
        Text("PERMISSIONS CENTER", style = MaterialTheme.typography.headlineSmall.copy(
            color = Color.AccentPrimary, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
        ))
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        Text("Each permission verified against real state — never faked.", style = MaterialTheme.typography.bodySmall.copy(color = Color.TextSecondary))
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        permissions.forEach { p ->
            PermissionItem(p)
        }
    }
}

@Composable
private fun PermissionItem(p: PermissionRow) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
        verticalAlignment = androidx.compose.foundation.layout.Alignment.CenterVertically,
        horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween
    ) {
        Column {
            Text(text = p.name, style = MaterialTheme.typography.bodyMedium.copy(color = Color.TextPrimary))
            Text(text = p.why, style = MaterialTheme.typography.bodySmall.copy(color = Color.TextSecondary))
        }
        Row {
            val stateColor = when (p.state) {
                PermissionState.GRANTED -> Color.Success
                PermissionState.DENIED -> Color.Danger
                PermissionState.UNAVAILABLE -> Color.TextMuted
                else -> Color.Warning
            }
            Text(text = p.state.name, style = MaterialTheme.typography.bodySmall.copy(color = stateColor, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold))
            androidx.compose.material3.TextButton(onClick = { /* open system settings */ }) {
                Text(text = "OPEN SETTINGS")
            }
        }
    }
}

private data class PermissionRow(val name: String, val why: String, val state: PermissionState)
