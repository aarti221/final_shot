package peakride.windows.engine

import peakride.windows.hardware.WindowsHardwareScanner
import peakride.windows.telemetry.WindowsTelemetryCollector
import peakride.core.adaptive.AdaptiveEngine
import peakride.core.performance.BottleneckAnalyzer
import peakride.core.thermal.ThermalEngine

class WindowsAdaptiveEngine(private val profile = WindowsHardwareScanner.scan()) {
    fun decide(): AdaptiveEngine.Decision {
        val s = WindowsTelemetryCollector.snapshot()
        val assessment = BottleneckAnalyzer.analyze(s)
        val supported: (String) -> Boolean = { id ->
            profile.capabilities.firstOrNull { it.id == id }?.state == peakride.core.entitlement.CapabilityState.SUPPORTED
        }
        return AdaptiveEngine.decide(
            assessment,
            thermalHot = false,
            batteryLow = false,
            gameForeground = true,
            capabilitySupported = supported
        )
    }
}
