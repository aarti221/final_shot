package peakride.android.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import peakride.android.ui.design.GameCard
import peakride.android.ui.design.PeakBackground
import peakride.android.ui.design.PeakRideHeader
import peakride.android.ui.design.PeakStatus
import peakride.android.gamedetection.AndroidGameDetector
import peakride.android.ui.tokens.PeakTokens
import peakride.android.ui.tokens.PeakTokens.Color

/**
 * Premium game launcher list. Same source of truth (AndroidGameDetector.installedGames()),
 * same honest empty state; restyled into selectable glass modules.
 */
@Composable
fun GamesScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val games = remember(context) { AndroidGameDetector(context).installedGames() }

    Box(modifier = modifier.fillMaxSize()) {
        PeakBackground()
        Column(
            modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp)
        ) {
            PeakRideHeader(
                status = PeakStatus.IDLE,
                statusLabel = "${games.size} detected on this device"
            )
            Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
            if (games.isEmpty()) {
                Text(
                    "GAME LIBRARY",
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontSize = PeakTokens.Type.Caption,
                        color = Color.TextMuted
                    )
                )
                Spacer(modifier = Modifier.height(PeakTokens.Spacing.Sm))
                Text(
                    "No games detected. PeakRide only lists titles the system reports as games; it does not guess.",
                    style = MaterialTheme.typography.bodyMedium.copy(color = Color.TextSecondary)
                )
            } else {
                games.forEach { game ->
                    GameCard(game = game)
                    Spacer(modifier = Modifier.size(PeakTokens.Spacing.Md))
                }
            }
        }
    }
}
