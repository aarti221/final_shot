package peakride.android.engine

import peakride.core.adaptive.AdaptiveEngine
import peakride.core.capabilities.Capability
import peakride.core.capabilities.DevicePerformanceProfile
import peakride.core.performance.BottleneckAssessment
import peakride.core.telemetry.TelemetrySnapshot

/** Android bridge to shared adaptive engine. Real adapter; no fake results. */
class AdaptiveEngineAdapter(private val profile: DevicePerformanceProfile) {
    fun decide(snapshot: TelemetrySnapshot): AdaptiveEngine.Decision {
        val assessment = peakride.core.performance.BottleneckAnalyzer.analyze(snapshot)
        val supported: (String) -> Boolean = { id ->
            profile.capabilities.firstOrNull { it.id == id }?.state == peakride.core.entitlement.CapabilityState.SUPPORTED
        }
        return AdaptiveEngine.decide(
            assessment,
            thermalHot = peakride.core.thermal.ThermalEngine.classify(
                snapshot.cpuTempC, snapshot.gpuTempC, snapshot.batteryTempC, snapshot.skinTempC, false
            ) == peakride.core.thermal.ThermalState.HOT ||
                peakride.core.thermal.ThermalEngine.classify(
                    snapshot.cpuTempC, snapshot.gpuTempC, snapshot.batteryTempC, snapshot.skinTempC, false
                ) == peakride.core.thermal.ThermalState.THERMAL_LIMITING,
            batteryLow = (snapshot.batteryPercent ?: 100.0) < 20.0,
            gameForeground = true,
            capabilitySupported = supported
        )
    }

    fun capabilityState(id: String): peakride.core.entitlement.CapabilityState? =
        profile.capabilities.firstOrNull { it.id == id }?.state
}
