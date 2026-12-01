package peakride.android

import android.os.Bundle
import android.os.Handler
import android.os.HandlerThread
import android.os.Looper
import android.os.Process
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
import java.util.concurrent.atomic.AtomicBoolean
import peakride.android.engine.AdaptiveEngineAdapter
import peakride.android.permissions.LivePermissions
import peakride.android.session.SessionRecorder
import peakride.android.settings.SettingsStore
import peakride.android.telemetry.LiveMetrics
import peakride.android.ui.glass.GlassController
import peakride.android.ui.glass.PeakGlassProvider
import peakride.android.ui.nav.NavDestination
import peakride.android.ui.nav.PeakNavigationShell
import peakride.android.ui.screens.BoostScreen
import peakride.android.ui.screens.GamesScreen
import peakride.android.ui.screens.HomeScreen
import peakride.android.ui.screens.InsightsScreen
import peakride.android.ui.screens.OnboardingScreen
import peakride.android.ui.screens.settings.SettingsDestination
import peakride.android.ui.screens.settings.SettingsHub
import peakride.android.ui.theme.PeakTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue

class MainActivity : ComponentActivity() {
    private val metricsHandler = Handler(Looper.getMainLooper())
    private val telemetryThread = HandlerThread("PeakRideTelemetry", Process.THREAD_PRIORITY_BACKGROUND).apply { start() }
    private val telemetryHandler = Handler(telemetryThread.looper)
    private val sampleInProgress = AtomicBoolean(false)
    private val metricsTicker = object : Runnable {
        override fun run() {
            if (sampleInProgress.compareAndSet(false, true)) {
                telemetryHandler.post {
                    try {
                        val metrics = LiveMetrics.read(this@MainActivity)
                        val permissions = LivePermissions.read(this@MainActivity)
                        metricsHandler.post {
                            if (!isFinishing && !isDestroyed) {
                                LiveMetrics.publish(metrics)
                                LivePermissions.publish(permissions)
                                SessionRecorder.onSample(this@MainActivity, metrics.game, metrics.telemetry)
                            }
                        }
                    } catch (_: RuntimeException) {
                        // Keep the last valid reading; a failed probe does not fabricate values.
                    } finally {
                        sampleInProgress.set(false)
                    }
                }
            }
            metricsHandler.postDelayed(this, 1000L)
        }
    }

    override fun onResume() {
        super.onResume()
        LiveMetrics.onShizukuChanged()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        peakride.android.shizuku.ShizukuManager.init(this)
        peakride.android.shizuku.ShizukuManager.verifyService()
        metricsHandler.post(metricsTicker)
        setContent {
            val glassController = remember { GlassController(this@MainActivity) }
            PeakGlassProvider(glassController) {
                PeakTheme(dark = true) {
                    Surface(
                        modifier = Modifier.fillMaxSize(),
                        color = Color(0xFF05070A)
                    ) {
                        val profile = remember { CapabilityScanner.scan(this@MainActivity) }
                        val engine = remember(profile) { AdaptiveEngineAdapter(profile) }
                        var selectedTab by rememberSaveable { mutableIntStateOf(NavDestination.HOME.ordinal) }
                        var selectedSetting by rememberSaveable { mutableStateOf<String?>(null) }
                        val onboardingDone = SettingsStore.getBoolean(
                            this@MainActivity, "onboarding.complete", false
                        )
                        var showOnboarding by rememberSaveable { mutableStateOf(!onboardingDone) }
                        val destination = NavDestination.values()[
                            selectedTab.coerceIn(NavDestination.values().indices)
                        ]
                        BackHandler(enabled = destination != NavDestination.HOME || selectedSetting != null) {
                            if (selectedSetting != null) {
                                selectedSetting = null
                            } else {
                                selectedTab = NavDestination.HOME.ordinal
                            }
                        }
                        if (showOnboarding) {
                            OnboardingScreen(
                                profile = profile,
                                onComplete = {
                                    SettingsStore.setBoolean(
                                        this@MainActivity, "onboarding.complete", true
                                    )
                                    showOnboarding = false
                                }
                            )
                        } else {
                            PeakNavigationShell(
                                modifier = Modifier.fillMaxSize(),
                                selected = destination,
                                onDestinationSelected = { selected ->
                                    selectedTab = selected.ordinal
                                    if (selected != NavDestination.SETTINGS) selectedSetting = null
                                },
                                showNavigation = !(destination == NavDestination.SETTINGS && selectedSetting != null),
                                content = { zone ->
                                    when (zone) {
                                        NavDestination.HOME -> HomeScreen(
                                            profile = profile,
                                            engine = engine,
                                            onNavigate = { target ->
                                                selectedTab = target.ordinal
                                                selectedSetting = null
                                            }
                                        )
                                        NavDestination.GAMES -> GamesScreen()
                                        NavDestination.BOOST -> BoostScreen(
                                            profile = profile,
                                            engine = engine,
                                            onOpenPermissions = {
                                                selectedTab = NavDestination.SETTINGS.ordinal
                                                selectedSetting = "Permissions"
                                            }
                                        )
                                        NavDestination.INSIGHTS -> InsightsScreen()
                                        NavDestination.SETTINGS -> {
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
                            )
                        }
                    }
                }
            }
        }
    }

    override fun onDestroy() {
        metricsHandler.removeCallbacks(metricsTicker)
        telemetryHandler.removeCallbacksAndMessages(null)
        telemetryThread.quitSafely()
        super.onDestroy()
    }
}
