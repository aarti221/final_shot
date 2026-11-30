package peakride.windows.telemetry

import peakride.core.telemetry.TelemetrySnapshot

/** Windows telemetry collector; null where WMI/PDH/DXGI not accessible. */
object WindowsTelemetryCollector {
    fun snapshot(): TelemetrySnapshot {
        return TelemetrySnapshot(
            fps = null,
            cpuUtilPercent = null,
            gpuUtilPercent = null,
            ramUsedBytes = null,
            ramTotalBytes = Runtime.getRuntime().maxMemory(),
            batteryPercent = null,
            pingMs = null,
            packetLossPercent = null,
            refreshRateHz = null
        )
    }
}
