package peakride.android.ui.screens.settings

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

@Composable
fun PermissionsSettings(modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxSize().padding(24.dp)) {
        Text("PERMISSIONS", style = MaterialTheme.typography.headlineSmall.copy(color = Color.AccentPrimary, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold))
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        Text("Overlay · Usage Access · Notifications · Accessibility · Phone · Bluetooth · Battery optimization · Shizuku · Root", style = MaterialTheme.typography.bodyMedium.copy(color = Color.TextPrimary))
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        Text("Each permission: What it does → Why needed → What if denied → REAL system settings → Verify actual state.", style = MaterialTheme.typography.bodySmall.copy(color = Color.TextSecondary))
        Text("Never all at once. Never fake system dialogs.", style = MaterialTheme.typography.bodySmall.copy(color = Color.TextSecondary))
    }
}
