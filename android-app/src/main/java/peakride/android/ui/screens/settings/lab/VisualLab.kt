package peakride.android.ui.screens.settings.lab

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import peakride.android.ui.theme.PeakTokens
import peakride.android.ui.theme.PeakTokens.Color

@Composable
fun VisualLab(modifier: Modifier = Modifier) {
    val glassType by remember { mutableStateOf("Liquid") }
    val blur by remember { mutableStateOf(0.6f) }
    val opacity by remember { mutableStateOf(0.85f) }

    Column(modifier = modifier.fillMaxSize().padding(16.dp)) {
        Text("PEAKRIDE VISUAL LAB", style = MaterialTheme.typography.headlineSmall.copy(
            fontSize = PeakTokens.Type.Headline, color = Color.AccentPrimary, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
        ))
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Sm))
        Text("Live preview", style = MaterialTheme.typography.bodySmall.copy(color = Color.TextMuted))
        PeakGlassLabPreview(glassType = glassType, blur = blur, opacity = opacity)
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        Text("GLASS", style = MaterialTheme.typography.bodySmall.copy(color = Color.TextMuted))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween) {
            Text(text = glassType, style = MaterialTheme.typography.bodyMedium.copy(color = Color.TextPrimary))
            Button(onClick = { /* cycle */ }) { Text(text = "Cycle") }
        }
        Slider(value = blur, onValueChange = { blur = it }, valueRange = 0f..1f)
        Slider(value = opacity, onValueChange = { opacity = it }, valueRange = 0f..1f)
        Text("Changes update live. Unsupported parameters show LIMITED, never fake.", style = MaterialTheme.typography.bodySmall.copy(color = Color.TextSecondary))
    }
}

@Composable
private fun PeakGlassLabPreview(glassType: String, blur: Float, opacity: Float) {
    androidx.compose.foundation.layout.Box(
        modifier = Modifier.fillMaxWidth().height(200.dp).padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        androidx.compose.foundation.layout.Box(
            modifier = Modifier
                .size(140.dp)
                .background(Color(0xFF171D26))
                .border(1.dp, Color.GlassBorder, shape = PeakTokens.Shape.CornerMd),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "GLASS $glassType\nblur ${(blur * 100).toInt}% opacity ${(opacity * 100).toInt}%", 
                style = MaterialTheme.typography.bodySmall.copy(color = Color.TextPrimary),
                textAlign = androidx.compose.ui.text.TextAlign.Center)
        }
    }
}
