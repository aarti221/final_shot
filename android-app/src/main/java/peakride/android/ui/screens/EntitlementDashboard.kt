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

@Composable
fun EntitlementDashboard(modifier: Modifier = Modifier, plan: String = "FREE", owner: Boolean = false) {
    Column(modifier = modifier.fillMaxSize().padding(24.dp)) {
        Text("ENTITLEMENT", style = MaterialTheme.typography.headlineSmall.copy(
            color = Color.AccentPrimary, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
        ))
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = androidx.compose.foundation.layout.Alignment.CenterVertically,
            horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween
        ) {
            Text(text = "Current Plan", style = MaterialTheme.typography.bodySmall.copy(color = Color.TextMuted))
            Text(text = plan, style = MaterialTheme.typography.bodyMedium.copy(
                color = if (owner) Color.Success else Color.TextPrimary,
                fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
            ))
            if (owner) {
                Text(text = "OWNER ACCESS", style = MaterialTheme.typography.bodySmall.copy(
                    color = Color.Success, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
                ))
            }
        }
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        Text("All premium features register centrally via EntitlementManager.canUse(FEATURE_ID).", style = MaterialTheme.typography.bodySmall.copy(color = Color.TextSecondary))
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Sm))
        Text("Safety features (thermal protection, rollback, essential diagnostics) are never paywalled.", style = MaterialTheme.typography.bodySmall.copy(color = Color.TextSecondary))
    }
}
