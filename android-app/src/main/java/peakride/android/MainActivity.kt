package peakride.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import peakride.android.CapabilityScanner
import peakride.android.engine.AdaptiveEngineAdapter
import peakride.android.ui.nav.NavDestination
import peakride.android.ui.nav.PeakBottomNavigation
import peakride.android.ui.nav.PeakNavigationShell
import peakride.android.ui.screens.HomeScreen
import peakride.android.ui.screens.OnboardingScreen
import peakride.android.ui.screens.settings.SettingsHub
import peakride.android.ui.theme.PeakTheme
import peakride.core.capabilities.DevicePerformanceProfile

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PeakTheme(dark = true) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFF05070A)
                ) {
                    val profile = CapabilityScanner.scan(this@MainActivity)
                    val engine = AdaptiveEngineAdapter(profile)
                    var route by remember { mutableStateOf("home") }
                    var showOnboarding by remember { mutableStateOf(false) }
                    if (showOnboarding) {
                        OnboardingScreen(onComplete = { showOnboarding = false })
                    } else {
                        PeakNavigationShell(
                            modifier = Modifier.fillMaxSize(),
                            content = { destination ->
                                when (destination) {
                                    NavDestination.HOME -> HomeScreen(profile = profile, engine = engine)
                                    NavDestination.GAMES -> GamesScreen()
                                    NavDestination.PERFORMANCE -> PerformanceScreen()
                                    NavDestination.REPORTS -> ReportsScreen()
                                }
                            }
                        )
                        SettingsButton(onSettingsClick = { route = "settings" })
                        if (route == "settings") SettingsHub()
                    }
                }
            }
        }
    }
}

@Composable
private fun SettingsButton(onSettingsClick: () -> Unit) {
    IconButton(onClick = onSettingsClick) {
        Icon(
            imageVector = androidx.compose.material.icons.Icons.Default.Settings,
            contentDescription = "Settings",
            modifier = Modifier.size(24.dp)
        )
    }
}

@Composable
private fun GamesScreen() {
    Text(
        text = "GAMES\nAuto-detect games · Library · Profiles",
        style = MaterialTheme.typography.bodyMedium
    )
}

@Composable
private fun PerformanceScreen() {
    Text(
        text = "PERFORMANCE\nLIVE · SESSION · DEVICE",
        style = MaterialTheme.typography.bodyMedium
    )
}

@Composable
private fun ReportsScreen() {
    Text(
        text = "REPORTS\nHistorical sessions · Full report",
        style = MaterialTheme.typography.bodyMedium
    )
}
