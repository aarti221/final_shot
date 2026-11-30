package peakride.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import peakride.android.CapabilityScanner
import peakride.android.engine.AdaptiveEngineAdapter
import peakride.android.ui.nav.PeakNavigationShell
import peakride.android.ui.nav.NavDestination
import peakride.android.ui.screens.HomeScreen
import peakride.android.ui.theme.PeakTheme
import peakride.core.capabilities.DevicePerformanceProfile

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PeakTheme(dark = true) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = androidx.compose.ui.graphics.Color(0xFF05070A)
                ) {
                    val profile = CapabilityScanner.scan(this@MainActivity)
                    val engine = AdaptiveEngineAdapter(profile)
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
                }
            }
        }
    }
}

/** Stub screens (real content wired in later phases, honest empty states). */
@Composable
private fun GamesScreen() {
    androidx.compose.material3.Text(
        text = "GAMES\nAuto-detect games · Library · Profiles",
        style = androidx.compose.material3.MaterialTheme.typography.bodyMedium
    )
}

@Composable
private fun PerformanceScreen() {
    androidx.compose.material3.Text(
        text = "PERFORMANCE\nLIVE · SESSION · DEVICE",
        style = androidx.compose.material3.MaterialTheme.typography.bodyMedium
    )
}

@Composable
private fun ReportsScreen() {
    androidx.compose.material3.Text(
        text = "REPORTS\nHistorical sessions · Full report",
        style = androidx.compose.material3.MaterialTheme.typography.bodyMedium
    )
}
