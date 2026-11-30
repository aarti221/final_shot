package peakride.android.ui.screens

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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import peakride.android.ui.theme.PeakTokens
import peakride.android.ui.theme.PeakTokens.Color
import peakride.core.games.GameProfile

@Composable
fun GameProfilesScreen(modifier: Modifier = Modifier, games: List<GameProfile> = emptyList()) {
    Column(modifier = modifier.fillMaxSize().padding(24.dp)) {
        Text("GAME LIBRARY", style = MaterialTheme.typography.headlineSmall.copy(
            color = Color.AccentPrimary, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
        ))
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        if (games.isEmpty()) {
            Text("No games detected yet. Launch a game to create a profile.", style = MaterialTheme.typography.bodyMedium.copy(color = Color.TextSecondary))
        } else {
            games.forEach { game ->
                GameCard(game)
            }
        }
    }
}

@Composable
private fun GameCard(game: GameProfile) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        verticalAlignment = androidx.compose.foundation.layout.Alignment.CenterVertically,
        horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween
    ) {
        Column {
            Text(text = game.name, style = MaterialTheme.typography.bodyMedium.copy(color = Color.TextPrimary))
            Text(text = game.packageOrExecutable, style = MaterialTheme.typography.bodySmall.copy(color = Color.TextSecondary))
            Text(text = "Profile ${if (game.successfulOptimizations.isNotEmpty()) "Ready" else "Needs Calibration"}", style = MaterialTheme.typography.bodySmall.copy(color = Color.TextMuted))
        }
        Row {
            Button(onClick = { /* play */ }) { Text(text = "PLAY") }
            androidx.compose.material3.TextButton(onClick = { /* profile */ }) { Text(text = "PROFILE") }
        }
    }
}
