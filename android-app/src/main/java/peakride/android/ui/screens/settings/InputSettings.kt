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
fun InputSettings(modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxSize().padding(24.dp)) {
        Text("INPUT", style = MaterialTheme.typography.headlineSmall.copy(color = Color.AccentPrimary, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold))
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        Text("Controller mapping · Keyboard → Touch · Mouse → Touch · Sensitivity · Per-game profiles", style = MaterialTheme.typography.bodyMedium.copy(color = Color.TextPrimary))
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        Text("Only implements features allowed by platform permissions/APIs.", style = MaterialTheme.typography.bodySmall.copy(color = Color.TextSecondary))
    }
}
