package peakride.android.ui.nav

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import peakride.android.ui.theme.PeakGlassSurface
import peakride.android.ui.tokens.PeakTokens
import peakride.android.ui.tokens.PeakTokens.Color
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Circle
import androidx.compose.material.icons.filled.Settings

/**
 * Futuristic floating glass navigation bar. Selected item is subtly cyan-illuminated.
 * Same destinations, same callbacks as before; purely visual upgrade.
 */
@Composable
fun PeakBottomNavigation(
    items: List<NavDestination>,
    selected: Int,
    onDestinationSelected: (Int) -> Unit,
    onSettingsClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(PeakTokens.Shape.CornerFull))
                .background(Color.SurfaceGlassLight, RoundedCornerShape(PeakTokens.Shape.CornerFull))
                .border(1.dp, Color.GlassBorder, RoundedCornerShape(PeakTokens.Shape.CornerFull))
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            items.forEachIndexed { index, item ->
                NavItem(
                    item = item,
                    selected = selected == index,
                    onClick = { onDestinationSelected(index) }
                )
            }
            SettingsGear(onSettingsClick)
        }
    }
}

@Composable
private fun NavItem(item: NavDestination, selected: Boolean, onClick: () -> Unit) {
    Column(
        modifier = Modifier.clickable { onClick() },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(PeakTokens.Shape.CornerFull))
                .background(
                    color = if (selected) Color.AccentGlow else androidx.compose.ui.graphics.Color.Transparent,
                    shape = RoundedCornerShape(PeakTokens.Shape.CornerFull)
                )
                .padding(horizontal = 10.dp, vertical = 4.dp),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Filled.Circle,
                contentDescription = item.label,
                tint = if (selected) Color.AccentPrimary else Color.TextMuted,
                modifier = Modifier.size(20.dp)
            )
        }
        Text(
            text = item.label,
            style = MaterialTheme.typography.bodyMedium.copy(
                fontSize = PeakTokens.Type.Caption,
                color = if (selected) Color.TextPrimary else Color.TextMuted,
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal
            )
        )
    }
}

@Composable
private fun SettingsGear(onClick: () -> Unit) {
    IconButton(onClick = onClick) {
        Icon(
            imageVector = Icons.Default.Settings,
            contentDescription = "Settings",
            tint = Color.TextSecondary,
            modifier = Modifier.size(24.dp)
        )
    }
}

enum class NavDestination(val label: String) {
    HOME("HOME"), GAMES("GAMES"), PERFORMANCE("PERFORMANCE"), REPORTS("REPORTS")
}

@Composable
fun PeakNavigationShell(
    modifier: Modifier = Modifier,
    selected: NavDestination,
    onDestinationSelected: (NavDestination) -> Unit,
    onSettingsClick: () -> Unit = {},
    content: @Composable (NavDestination) -> Unit
) {
    Column(modifier = modifier) {
        content(selected)
        PeakBottomNavigation(
            items = NavDestination.values().toList(),
            selected = selected.ordinal,
            onDestinationSelected = { onDestinationSelected(NavDestination.values()[it]) },
            onSettingsClick = onSettingsClick,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
    }
}
