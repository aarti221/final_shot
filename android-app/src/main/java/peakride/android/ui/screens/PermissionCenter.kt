package peakride.android.ui.screens

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.provider.Settings
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import peakride.android.permissions.LivePermissions
import peakride.android.shizuku.ShizukuManager
import peakride.android.telemetry.LiveMetrics
import peakride.android.ui.tokens.PeakTokens
import peakride.android.ui.tokens.PeakTokens.Color
import peakride.core.permissions.PermissionState

private data class PermissionRow(val key: String, val name: String, val why: String)

private val PermissionRows = listOf(
    PermissionRow(LivePermissions.KEY_OVERLAY, "Overlay", "Gaming HUD metrics overlay"),
    PermissionRow(LivePermissions.KEY_USAGE, "Usage Access", "Foreground game detection"),
    PermissionRow(LivePermissions.KEY_NOTIFICATIONS, "Notifications", "Session, thermal and performance alerts"),
    PermissionRow(LivePermissions.KEY_ACCESSIBILITY, "Accessibility", "Optional features only"),
    PermissionRow(LivePermissions.KEY_PHONE, "Phone", "Gaming Call Mode only"),
    PermissionRow(LivePermissions.KEY_SHIZUKU, "Shizuku", "Advanced system controls"),
    PermissionRow(LivePermissions.KEY_ROOT, "Root", "Advanced controls; optional")
)

@Composable
fun PermissionCenter(modifier: Modifier = Modifier) {
    val states = LivePermissions.state.value
    val context = LocalContext.current

    Column(modifier = modifier.fillMaxSize().padding(24.dp)) {
        Text(
            "PERMISSIONS CENTER",
            style = MaterialTheme.typography.headlineSmall.copy(
                color = Color.AccentPrimary, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
            )
        )
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        Text(
            "Each permission is read from the system right now — never assumed.",
            style = MaterialTheme.typography.bodySmall.copy(color = Color.TextSecondary)
        )
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        val shizukuState = states[LivePermissions.KEY_SHIZUKU] ?: PermissionState.UNAVAILABLE
        Text(
            if (ShizukuManager.isAvailable) {
                "Shizuku granted${if (ShizukuManager.isRoot) " (root)" else " (shell)"}. " +
                    "Real frame data and safe shell commands are enabled."
            } else {
                "Shizuku is optional. Grant it to enable real frame-time telemetry and safe shell commands."
            },
            style = MaterialTheme.typography.bodySmall.copy(color = Color.TextSecondary)
        )
        if (shizukuState != PermissionState.GRANTED) {
            Spacer(modifier = Modifier.height(PeakTokens.Spacing.Sm))
            Button(onClick = {
                ShizukuManager.requestPermission()
                LiveMetrics.onShizukuChanged(context)
                LivePermissions.refresh(context)
            }) { Text("GRANT SHIZUKU") }
        }
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        PermissionRows.forEach { row ->
            val state = states[row.key] ?: PermissionState.NOT_REQUESTED
            PermissionItem(
                name = row.name,
                why = row.why,
                state = state,
                canOpenSettings = state != PermissionState.GRANTED &&
                    state != PermissionState.UNAVAILABLE,
                onOpenSettings = { openSettingsFor(context, row.key) }
            )
        }
        if (states.isEmpty()) {
            Text(
                "Permission state is still loading.",
                style = MaterialTheme.typography.bodySmall.copy(color = Color.TextMuted)
            )
        }
    }
}

@Composable
private fun PermissionItem(
    name: String,
    why: String,
    state: PermissionState,
    canOpenSettings: Boolean,
    onOpenSettings: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text(text = name, style = MaterialTheme.typography.bodyMedium.copy(color = Color.TextPrimary))
            Text(text = why, style = MaterialTheme.typography.bodySmall.copy(color = Color.TextSecondary))
        }
        Row {
            val stateColor = when (state) {
                PermissionState.GRANTED -> Color.Success
                PermissionState.DENIED -> Color.Danger
                PermissionState.UNAVAILABLE -> Color.TextMuted
                else -> Color.Warning
            }
            Text(
                text = state.name,
                style = MaterialTheme.typography.bodySmall.copy(color = stateColor, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold)
            )
            if (canOpenSettings) {
                TextButton(onClick = onOpenSettings) {
                    Text(text = "OPEN SETTINGS")
                }
            }
        }
    }
}

private fun openSettingsFor(context: Context, key: String) {
    val intent = when (key) {
        LivePermissions.KEY_OVERLAY ->
            Intent(
                Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                Uri.parse("package:${context.packageName}")
            )
        LivePermissions.KEY_USAGE -> Intent(Settings.ACTION_USAGE_ACCESS_SETTINGS)
        LivePermissions.KEY_NOTIFICATIONS ->
            Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS).putExtra(Settings.EXTRA_APP_PACKAGE, context.packageName)
        LivePermissions.KEY_ACCESSIBILITY -> Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)
        LivePermissions.KEY_SHIZUKU -> Intent("moe.shizuku.manager.permission.API_V23")
            .setPackage("moe.shizuku.manager")
        LivePermissions.KEY_ROOT ->
            Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.parse("package:${context.packageName}"))
        else -> Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.parse("package:${context.packageName}"))
    }
    runCatching { context.startActivity(intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)) }
}
