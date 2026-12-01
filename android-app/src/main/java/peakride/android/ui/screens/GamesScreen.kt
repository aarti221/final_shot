package peakride.android.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import peakride.android.gamedetection.AndroidGameDetector
import peakride.android.ui.tokens.PeakTokens
import peakride.android.ui.tokens.PeakTokens.Color
import peakride.core.games.GameProfile

@Composable
fun GamesScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val games = remember(context) { AndroidGameDetector(context).installedGames() }

    Column(modifier = modifier.fillMaxSize().padding(16.dp)) {
        Text(
            "GAMES",
            style = MaterialTheme.typography.headlineSmall.copy(
                color = Color.AccentPrimary, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
            )
        )
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        Text(
            "${games.size} detected on this device",
            style = MaterialTheme.typography.bodySmall.copy(color = Color.TextSecondary)
        )
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Md))

        if (games.isEmpty()) {
            Text(
                "No games detected. PeakRide only lists titles the system reports as games; it does not guess.",
                style = MaterialTheme.typography.bodyMedium.copy(color = Color.TextMuted)
            )
        } else {
            games.forEach { game ->
                GameRow(game)
            }
        }
    }
}

@Composable
private fun GameRow(game: GameProfile) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text(text = game.name, style = MaterialTheme.typography.bodyMedium.copy(color = Color.TextPrimary))
            Text(
                text = game.packageOrExecutable,
                style = MaterialTheme.typography.bodySmall.copy(color = Color.TextSecondary)
            )
        }
        Text(
            text = "Profile target ${game.targetFps} FPS",
            style = MaterialTheme.typography.bodySmall.copy(color = Color.TextMuted)
        )
    }
}
