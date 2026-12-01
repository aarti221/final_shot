package peakride.android.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import peakride.android.ui.tokens.PeakTokens
import peakride.android.ui.tokens.PeakTokens.Color
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Circle
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.runtime.getValue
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
fun RedeemCouponScreen(
    modifier: Modifier = Modifier,
    onRedeem: (String) -> String = { "Coupon validation is unavailable. No entitlement was changed." }
) {
    var code by remember { mutableStateOf("") }
    var result by remember { mutableStateOf<String?>(null) }
    Column(modifier = modifier.fillMaxSize().padding(24.dp)) {
        Text("REDEEM COUPON", style = androidx.compose.material3.MaterialTheme.typography.headlineSmall.copy(
            color = Color.AccentPrimary, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
        ))
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        OutlinedTextField(
            value = code,
            onValueChange = { code = it },
            label = { Text(text = "Enter coupon code") },
            placeholder = { Text(text = "PEAKRIDE-XXXX") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Md))
        Button(onClick = { result = onRedeem(code) }, enabled = code.isNotBlank(), modifier = Modifier.fillMaxWidth()) {
            Text(text = "Redeem")
        }
        result?.let { r ->
            Spacer(modifier = Modifier.height(PeakTokens.Spacing.Md))
            Text(text = r, style = androidx.compose.material3.MaterialTheme.typography.bodyMedium.copy(
                color = if (r.contains("success", ignoreCase = true)) Color.Success else Color.TextMuted
            ))
        }
    }
}
