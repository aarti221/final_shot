package peakride.windows.engine

import peakride.windows.hardware.WindowsHardwareScanner
import peakride.windows.telemetry.WindowsTelemetryCollector
import peakride.core.adaptive.AdaptiveEngine
import peakride.core.performance.BottleneckAnalyzer
import peakride.core.thermal.ThermalEngine

class WindowsAdaptiveEngine {
    private val profile = WindowsHardwareScanner.scan()

    fun decide(): AdaptiveEngine.Decision {
        val s = WindowsTelemetryCollector.snapshot()
        val assessment = BottleneckAnalyzer.analyze(s)
        return AdaptiveEngine.decide(
            assessment,
            thermalHot = false,
            batteryLow = false,
            gameForeground = true,
            capabilitySupported = { id: String ->
                profile.capabilities.firstOrNull { c -> c.id == id }?.state == peakride.core.entitlement.CapabilityState.SUPPORTED
            }
        )
    }
}
