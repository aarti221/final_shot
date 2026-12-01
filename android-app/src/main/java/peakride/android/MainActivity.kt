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
import peakride.android.permissions.LivePermissions
import peakride.android.session.SessionRecorder
import peakride.android.telemetry.LiveMetrics
import peakride.android.ui.nav.NavDestination
import peakride.android.ui.nav.PeakBottomNavigation
import peakride.android.ui.nav.PeakNavigationShell
import peakride.android.ui.screens.FullSessionReport
import peakride.android.ui.screens.GamesScreen
import peakride.android.ui.screens.HomeScreen
import peakride.android.ui.screens.OnboardingScreen
import peakride.android.ui.screens.PermissionCenter
import peakride.android.ui.screens.PerformanceScreen
import peakride.android.ui.screens.RedeemCouponScreen
import peakride.android.ui.screens.ReportsScreen
import peakride.android.ui.theme.PeakTheme
import peakride.core.capabilities.DevicePerformanceProfile
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
import androidx.compose.material3.Switch
import androidx.compose.runtime.getValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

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
                        when (route) {
                            "settings" -> PermissionCenter()
                            "redeem" -> RedeemCouponScreen()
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
