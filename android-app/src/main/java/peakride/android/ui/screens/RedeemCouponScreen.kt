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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import peakride.android.ui.theme.PeakTokens
import peakride.android.ui.theme.PeakTokens.Color

@Composable
fun RedeemCouponScreen(modifier: Modifier = Modifier, onRedeem: (String) -> Unit = {}) {
    val code by remember { mutableStateOf("") }
    val result by remember { mutableStateOf<String?>(null) }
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
        Button(onClick = { onRedeem(code) }, modifier = Modifier.fillMaxWidth()) {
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
