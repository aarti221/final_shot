package peakride.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import peakride.android.engine.AdaptiveEngineAdapter
import peakride.android.permissions.LivePermissions
import peakride.android.session.SessionRecorder
import peakride.android.telemetry.LiveMetrics
import peakride.android.ui.nav.NavDestination
import peakride.android.ui.nav.PeakNavigationShell
import peakride.android.ui.screens.GamesScreen
import peakride.android.ui.screens.HomeScreen
import peakride.android.ui.screens.OnboardingScreen
import peakride.android.ui.screens.PerformanceScreen
import peakride.android.ui.screens.ReportsScreen
import peakride.android.ui.screens.settings.SettingsDestination
import peakride.android.ui.screens.settings.SettingsHub
import peakride.android.ui.theme.PeakTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue

class MainActivity : ComponentActivity() {
    private val metricsHandler = android.os.Handler(android.os.Looper.getMainLooper())
    private val metricsTicker = object : Runnable {
        override fun run() {
            LiveMetrics.refresh(this@MainActivity)
            LivePermissions.refresh(this@MainActivity)
            SessionRecorder.onSample(this@MainActivity, LiveMetrics.gameState.value, LiveMetrics.state.value)
            metricsHandler.postDelayed(this, 1000L)
        }
    }

    override fun onResume() {
        super.onResume()
        peakride.android.shizuku.ShizukuManager.verifyService()
        LiveMetrics.onShizukuChanged(this)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        peakride.android.shizuku.ShizukuManager.init(this)
        peakride.android.shizuku.ShizukuManager.verifyService()
        LiveMetrics.refresh(this)
        LivePermissions.refresh(this)
        metricsHandler.post(metricsTicker)
        setContent {
            PeakTheme(dark = true) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFF05070A)
                ) {
                    val profile = remember { CapabilityScanner.scan(this@MainActivity) }
                    val engine = remember(profile) { AdaptiveEngineAdapter(profile) }
                    var route by remember { mutableStateOf("home") }
                    var selectedSetting by remember { mutableStateOf<String?>(null) }
                    var selectedTab by rememberSaveable { mutableIntStateOf(NavDestination.HOME.ordinal) }
                    var showOnboarding by remember { mutableStateOf(false) }
                    BackHandler(enabled = route != "home" || selectedSetting != null) {
                        if (selectedSetting != null) selectedSetting = null else route = "home"
                    }
                    if (showOnboarding) {
                        OnboardingScreen(onComplete = { showOnboarding = false })
                    } else {
                        when (route) {
                            "home" -> PeakNavigationShell(
                                modifier = Modifier.fillMaxSize(),
                                selected = NavDestination.values()[selectedTab.coerceIn(NavDestination.values().indices)],
                                onDestinationSelected = { selectedTab = it.ordinal },
                                onSettingsClick = { route = "settings" },
                                content = { destination ->
                                    when (destination) {
                                        NavDestination.HOME -> HomeScreen(
                                            profile = profile,
                                            engine = engine,
                                            onNavigate = { selectedTab = it.ordinal }
                                        )
                                        NavDestination.GAMES -> GamesScreen()
                                        NavDestination.PERFORMANCE -> PerformanceScreen()
                                        NavDestination.REPORTS -> ReportsScreen()
                                    }
                                }
                            )
                            "settings" -> {
                                val setting = selectedSetting
                                if (setting == null) {
                                    SettingsHub(onOpenCategory = { selectedSetting = it })
                                } else {
                                    SettingsDestination(
                                        title = setting,
                                        profile = profile,
                                        onBack = { selectedSetting = null },
                                        onRedeem = { selectedSetting = "Redeem Coupon" }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    override fun onDestroy() {
        metricsHandler.removeCallbacks(metricsTicker)
        super.onDestroy()
    }
}
