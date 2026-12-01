package peakride.android.ui.nav

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.unit.dp
import peakride.android.ui.theme.PeakGlassSurface
import peakride.android.ui.tokens.PeakTokens
import peakride.android.ui.tokens.PeakTokens.Color
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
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
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@Composable
fun PeakBottomNavigation(
    items: List<NavDestination>,
    selected: Int,
    onDestinationSelected: (Int) -> Unit,
    onSettingsClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp)
            .background(Color.BackgroundDark)
            .border(1.dp, Color.GlassBorder, shape = RoundedCornerShape(PeakTokens.Shape.CornerFull))
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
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
        Icon(
            imageVector = androidx.compose.material.icons.Icons.Filled.Circle,
            contentDescription = item.label,
            tint = if (selected) Color.AccentPrimary else Color.TextMuted,
            modifier = androidx.compose.ui.Modifier.size(20.dp)
        )
        Text(
            text = item.label,
            style = MaterialTheme.typography.bodyMedium.copy(
                fontSize = PeakTokens.Type.Caption,
                color = if (selected) Color.TextPrimary else Color.TextMuted
            )
        )
    }
}

@Composable
private fun SettingsGear(onClick: () -> Unit) {
    IconButton(onClick = onClick) {
        Icon(
            imageVector = androidx.compose.material.icons.Icons.Default.Settings,
            contentDescription = "Settings",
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
    onSettingsClick: () -> Unit = {},
    content: @Composable (NavDestination) -> Unit
) {
    var selected by rememberSaveable { mutableStateOf(NavDestination.HOME.ordinal) }
    Column(modifier = modifier) {
        content(NavDestination.values()[selected])
        PeakBottomNavigation(
            items = NavDestination.values().toList(),
            selected = selected,
            onDestinationSelected = { selected = it },
            onSettingsClick = onSettingsClick,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
    }
}
