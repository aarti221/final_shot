package peakride.android.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import peakride.android.ui.tokens.PeakTokens
import peakride.android.ui.tokens.PeakTokens.Color
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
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
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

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
