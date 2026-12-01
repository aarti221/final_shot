package peakride.android.ui.design

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import peakride.android.ui.tokens.PeakTokens
import peakride.android.ui.tokens.PeakTokens.Color

/**
 * Single telemetry pod: label, huge readable value, status line and status colour.
 * Value source stays with the caller; nothing here estimates.
 */
@Composable
fun MetricPod(
    label: String,
    value: String,
    statusLabel: String,
    statusColor: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .background(PeakTokens.Color.SurfaceGraphite, RoundedCornerShape(PeakTokens.Shape.CornerMd))
            .border(1.dp, PeakTokens.Color.GlassBorder, RoundedCornerShape(PeakTokens.Shape.CornerMd))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall.copy(
                fontSize = PeakTokens.Type.Caption,
                color = Color.TextMuted,
                letterSpacing = 2.sp
            )
        )
        Spacer(modifier = Modifier.size(8.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.displayLarge.copy(
                fontSize = PeakTokens.Type.Display,
                color = Color.TextPrimary,
                fontWeight = FontWeight.ExtraBold
            )
        )
        Spacer(modifier = Modifier.size(8.dp))
        Text(
            text = statusLabel,
            style = MaterialTheme.typography.bodySmall.copy(
                fontSize = PeakTokens.Type.Caption,
                color = statusColor,
                letterSpacing = 2.sp
            )
        )
    }
}
