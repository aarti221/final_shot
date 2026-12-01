package peakride.android.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import peakride.android.ui.design.GameIntelligenceCard
import peakride.android.ui.design.LivePerformanceGraph
import peakride.android.ui.design.MetricPod
import peakride.android.ui.design.PeakBackground
import peakride.android.ui.design.PeakRideHeader
import peakride.android.ui.design.PeakStatus
import peakride.android.ui.design.PerformanceAdvisorCard
import peakride.android.ui.design.TelemetryCore
import peakride.android.engine.AdaptiveEngineAdapter
import peakride.android.telemetry.LiveMetrics
import peakride.android.ui.nav.NavDestination
import peakride.android.ui.tokens.PeakTokens
import peakride.android.ui.tokens.PeakTokens.Color
import peakride.core.adaptive.AdaptiveEngine
import peakride.core.capabilities.DevicePerformanceProfile
import peakride.core.performance.BottleneckAnalyzer

/**
 * PeakRide command home: futuristic performance command center built from the shared design
 * system. All values come from real telemetry; unavailable stays unavailable.
 */
@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    profile: DevicePerformanceProfile? = null,
    engine: AdaptiveEngineAdapter? = null,
    onNavigate: (NavDestination) -> Unit = {}
) {
    val telemetry = LiveMetrics.state.value
    val game = LiveMetrics.gameState.value
    val assessment = remember(telemetry, game?.targetFps) {
        BottleneckAnalyzer.analyze(telemetry, game?.targetFps?.toDouble() ?: 60.0)
    }
    val decision = engine?.decide(telemetry, gameForeground = game != null)

    val fpsHistory = remember { mutableStateListOf<Float>() }
    SideEffect {
        val fps = telemetry.fps
        if (fps != null) {
            val value = fps.toFloat()
            if (fpsHistory.isEmpty() || fpsHistory.last() != value) fpsHistory.add(value)
            while (fpsHistory.size > 180) fpsHistory.removeAt(0)
        }
    }

    val peakStatus = statusFor(decision, gameForeground = game != null)
    val statusLabel = if (engine == null) {
        "Analysis unavailable"
    } else {
        "Monitoring · ${decision?.state?.name?.replace('_', ' ') ?: "IDLE"}"
    }

    Box(modifier = modifier.fillMaxSize()) {
        PeakBackground()
        Column(
            modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp)
        ) {
            PeakRideHeader(
                status = peakStatus,
                statusLabel = statusLabel
            )
            Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
            TelemetryCore(
                telemetry = telemetry,
                stateLabel = statusLabel,
                gameActive = game != null,
                targetFps = game?.targetFps?.toDouble() ?: 60.0
            )
            Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
            LivePerformanceGraph(points = fpsHistory, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))

            Row(horizontalArrangement = Arrangement.spacedBy(PeakTokens.Spacing.Md)) {
                MetricPod(
                    label = "FPS",
                    value = telemetry.fps.fps(),
                    statusLabel = if (telemetry.fps != null) "MEASURED" else "UNAVAILABLE",
                    statusColor = if (telemetry.fps != null) Color.AccentPrimary else Color.TextMuted,
                    modifier = Modifier.weight(1f)
                )
                MetricPod(
                    label = "FRAME TIME",
                    value = telemetry.frameTimeMs.milliseconds(),
                    statusLabel = if (telemetry.frameTimeMs != null) "MEASURED" else "UNAVAILABLE",
                    statusColor = if (telemetry.frameTimeMs != null) Color.AccentPrimary else Color.TextMuted,
                    modifier = Modifier.weight(1f)
                )
            }
            Spacer(modifier = Modifier.height(PeakTokens.Spacing.Md))
            Row(horizontalArrangement = Arrangement.spacedBy(PeakTokens.Spacing.Md)) {
                MetricPod(
                    label = "GPU",
                    value = telemetry.gpuUtilPercent.percent(),
                    statusLabel = if (telemetry.gpuUtilPercent != null) "DETECTED" else "UNAVAILABLE",
                    statusColor = if (telemetry.gpuUtilPercent != null) Color.AccentPrimary else Color.TextMuted,
                    modifier = Modifier.weight(1f)
                )
                MetricPod(
                    label = "CPU",
                    value = telemetry.cpuUtilPercent.percent(),
                    statusLabel = if (telemetry.cpuUtilPercent != null) "DETECTED" else "UNAVAILABLE",
                    statusColor = if (telemetry.cpuUtilPercent != null) Color.AccentPrimary else Color.TextMuted,
                    modifier = Modifier.weight(1f)
                )
            }
            Spacer(modifier = Modifier.height(PeakTokens.Spacing.Md))
            Row(horizontalArrangement = Arrangement.spacedBy(PeakTokens.Spacing.Md)) {
                MetricPod(
                    label = "RAM",
                    value = telemetry.ramUsedPercent(),
                    statusLabel = if (telemetry.ramTotalBytes != null && telemetry.ramUsedBytes != null) "DETECTED" else "UNAVAILABLE",
                    statusColor = if (telemetry.ramTotalBytes != null && telemetry.ramUsedBytes != null) Color.AccentPrimary else Color.TextMuted,
                    modifier = Modifier.weight(1f)
                )
                MetricPod(
                    label = "BATTERY",
                    value = telemetry.batteryPercent.percent(),
                    statusLabel = if (telemetry.batteryPercent != null) "DETECTED" else "UNAVAILABLE",
                    statusColor = if (telemetry.batteryPercent != null) Color.AccentPrimary else Color.TextMuted,
                    modifier = Modifier.weight(1f)
                )
            }
            Spacer(modifier = Modifier.height(PeakTokens.Spacing.Md))
            Row(horizontalArrangement = Arrangement.spacedBy(PeakTokens.Spacing.Md)) {
                MetricPod(
                    label = "TEMPERATURE",
                    value = telemetry.batteryTempC.celsius(),
                    statusLabel = if (telemetry.batteryTempC != null) "MONITORED" else "UNAVAILABLE",
                    statusColor = if (telemetry.batteryTempC != null) Color.Warning else Color.TextMuted,
                    modifier = Modifier.weight(1f)
                )
                MetricPod(
                    label = "PING",
                    value = telemetry.pingMs.milliseconds(),
                    statusLabel = if (telemetry.pingMs != null) "DETECTED" else "UNAVAILABLE",
                    statusColor = if (telemetry.pingMs != null) Color.AccentPrimary else Color.TextMuted,
                    modifier = Modifier.weight(1f)
                )
                MetricPod(
                    label = "REFRESH",
                    value = telemetry.refreshRateHz.hertz(),
                    statusLabel = if (telemetry.refreshRateHz != null) "DETECTED" else "UNAVAILABLE",
                    statusColor = if (telemetry.refreshRateHz != null) Color.AccentPrimary else Color.TextMuted,
                    modifier = Modifier.weight(1f)
                )
            }
            Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))

            GameIntelligenceCard(
                game = game,
                performanceLabel = if (game != null) {
                    decision?.state?.name?.replace('_', ' ')
                } else {
                    null
                }
            )
            Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))

            PerformanceAdvisorCard(
                bottleneck = assessment.bottleneck.name,
                confidence = assessment.confidencePercent,
                evidence = assessment.evidence,
                insufficient = assessment.confidencePercent < 50,
                onViewDetails = { onNavigate(NavDestination.PERFORMANCE) }
            )
            Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))

            PeakQuickActions(game, onNavigate)
        }
    }
}

/** Maps an adaptive operating state onto the design system status indicator. */
private fun statusFor(decision: AdaptiveEngine.Decision?, gameForeground: Boolean): PeakStatus = when {
    decision == null -> PeakStatus.SYSTEM
    !gameForeground -> PeakStatus.IDLE
    decision.state == AdaptiveEngine.OperatingState.THERMAL_CONTROL -> PeakStatus.WARNING
    decision.state == AdaptiveEngine.OperatingState.RECOVERY -> PeakStatus.WARNING
    decision.state == AdaptiveEngine.OperatingState.OPTIMAL ||
        decision.state == AdaptiveEngine.OperatingState.SUSTAINED_PERFORMANCE -> PeakStatus.OPTIMAL
    else -> PeakStatus.ACTIVE
}

@Composable
private fun PeakQuickActions(game: peakride.core.games.GameProfile?, onNavigate: (NavDestination) -> Unit) {
    val context = LocalContext.current
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        QuickAction("Launch Game", game != null, true) {
            val launch = game?.let { context.packageManager.getLaunchIntentForPackage(it.packageOrExecutable) }
            if (launch != null) runCatching { context.startActivity(launch) }
        }
        QuickAction("Game Library", true, true) { onNavigate(NavDestination.GAMES) }
        QuickAction("Start Diagnostics", true, true) { onNavigate(NavDestination.PERFORMANCE) }
        QuickAction("Session History", true, true) { onNavigate(NavDestination.REPORTS) }
    }
}

@Composable
private fun QuickAction(label: String, enabled: Boolean, primary: Boolean, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        enabled = enabled,
        colors = if (primary) ButtonDefaults.buttonColors(containerColor = Color.AccentPrimary)
        else ButtonDefaults.outlinedButtonColors()
    ) {
        Text(text = label)
    }
}
