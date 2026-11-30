package peakride.android.ui.screens

import androidx.compose.foundation.layout.Column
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
fun OnboardingScreen(modifier: Modifier = Modifier, onComplete: () -> Unit) {
    Column(modifier = modifier.fillMaxSize().padding(24.dp)) {
        Text("PEAKRIDE", style = MaterialTheme.typography.displayMedium.copy(
            color = Color.AccentPrimary, fontWeight = androidx.compose.ui.text.font.FontWeight.ExtraBold
        ))
        androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(32.dp))
        Text("Real device scan — no fake progress.", style = MaterialTheme.typography.bodyMedium.copy(color = Color.TextSecondary))
        androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(16.dp))
        Text("CPU ✓   GPU ✓   RAM ✓   DISPLAY ✓   THERMAL ✓   GRAPHICS ✓   NETWORK ✓", style = MaterialTheme.typography.bodyMedium.copy(color = Color.TextPrimary))
        androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(24.dp))
        Text("Permissions explained first — never all at once.", style = MaterialTheme.typography.bodySmall.copy(color = Color.TextSecondary))
        androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(24.dp))
        Text("Visual setup: Liquid · Frost · Crystal · Minimal · Cinematic", style = MaterialTheme.typography.bodyMedium.copy(color = Color.TextPrimary))
        androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(32.dp))
        Button(onClick = onComplete) {
            Text(text = "ENTER PEAKRIDE")
        }
    }
}
