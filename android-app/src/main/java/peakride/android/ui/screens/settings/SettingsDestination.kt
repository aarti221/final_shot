package peakride.android.ui.screens.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import peakride.android.ui.screens.CapabilityMatrixScreen
import peakride.android.ui.screens.EntitlementDashboard
import peakride.android.ui.screens.PerformanceScreen
import peakride.android.ui.screens.PermissionCenter
import peakride.android.ui.screens.RedeemCouponScreen
import peakride.android.ui.screens.settings.lab.VisualLab
import peakride.core.capabilities.DevicePerformanceProfile

/** Routes the settings hub into the implemented setting screens. */
@Composable
fun SettingsDestination(
    title: String,
    profile: DevicePerformanceProfile,
    onBack: () -> Unit,
    onRedeem: () -> Unit
) {
    Column(Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(onClick = onBack) { Text("Back") }
            Text(title.uppercase(), style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(top = 12.dp))
        }
        when (title) {
            "Account & Profile" -> Column(Modifier.weight(1f)) {
                Button(onClick = onRedeem, modifier = Modifier.padding(horizontal = 16.dp)) { Text("Redeem Coupon") }
                EntitlementDashboard(modifier = Modifier.weight(1f))
            }
            "Device" -> CapabilityMatrixScreen(modifier = Modifier.weight(1f), profile = profile)
            "Adaptive Engine" -> AdaptiveEngineSettings(Modifier.weight(1f))
            "Display & Smoothness" -> DisplaySettings(Modifier.weight(1f))
            "Performance" -> AdvancedSettings(Modifier.weight(1f))
            "Thermal & Battery" -> ThermalBatterySettings(Modifier.weight(1f))
            "Memory" -> MemorySettings(Modifier.weight(1f))
            "Games" -> GamesSettings(Modifier.weight(1f))
            "Overlay" -> OverlaySettings(Modifier.weight(1f))
            "Input" -> InputSettings(Modifier.weight(1f))
            "Network" -> NetworkSettings(Modifier.weight(1f))
            "Call Mode" -> CallModeSettings(Modifier.weight(1f))
            "Visual Lab" -> VisualLab(Modifier.weight(1f))
            "Permissions" -> PermissionCenter(Modifier.weight(1f))
            "Privacy & Security" -> PrivacySecuritySettings(Modifier.weight(1f))
            "Notifications" -> NotificationsSettings(Modifier.weight(1f))
            "Data & Storage" -> DataStorageSettings(Modifier.weight(1f))
            "Advanced" -> AdvancedSettings(Modifier.weight(1f))
            "About" -> AboutSettings(Modifier.weight(1f))
            "Redeem Coupon" -> RedeemCouponScreen(
                modifier = Modifier.weight(1f),
                onRedeem = { "Coupon validation service is not configured. No entitlement was changed." }
            )
            else -> Text("This setting is unavailable.", modifier = Modifier.padding(16.dp))
        }
    }
}
