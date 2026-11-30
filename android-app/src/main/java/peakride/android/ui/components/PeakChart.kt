package peakride.android.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.DrawScope
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.unit.dp
import peakride.android.ui.theme.PeakTokens
import peakride.android.ui.theme.PeakTokens.Color

/** Glass line chart for FPS/frame-time/timeline. Honest empty state. */
@Composable
fun PeakChart(
    modifier: Modifier = Modifier,
    title: String = "FPS",
    points: List<Float> = emptyList(),
    color: Color = Color.ChartLine
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .height(200.dp)
            .padding(16.dp)
            .background(Color.SurfaceBright)
            .border(1.dp, Color.GlassBorder, shape = PeakTokens.Shape.CornerMd)
    ) {
        Text(text = title, style = MaterialTheme.typography.bodySmall.copy(color = Color.TextMuted))
        if (points.isEmpty()) {
            Text(text = "No data yet", style = MaterialTheme.typography.bodySmall.copy(color = Color.TextMuted))
        } else {
            Canvas(
                modifier = Modifier.fillMaxWidth().height(140.dp)
            ) {
                val w = size.width
                val h = size.height
                val max = points.maxOrNull() ?: 1f
                val step = w / (points.size - 1).coerceAtLeast(1)
                // draw line
                var prevX = 0f
                var prevY = h - (points[0] / max) * h
                for (i in 1 until points.size) {
                    val x = i * step
                    val y = h - (points[i] / max) * h
                    drawLine(
                        color = color,
                        start = androidx.compose.ui.offset.Offset(prevX, prevY),
                        end = androidx.compose.ui.offset.Offset(x, y),
                        strokeWidth = 2f,
                        cap = StrokeCap.Round
                    )
                    prevX = x
                    prevY = y
                }
                // dots
                for (i in points.indices) {
                    val x = i * step
                    val y = h - (points[i] / max) * h
                    drawCircle(
                        color = color,
                        center = androidx.compose.ui.offset.Offset(x, y),
                        radius = 3f
                    )
                }
            }
        }
    }
}

/** Border helper used by Chart surface. */
private fun Modifier.border(width: androidx.compose.ui.unit.Dp, color: Color, shape: androidx.compose.ui.unit.Dp): Modifier =
    androidx.compose.foundation.border(width, color, shape)
