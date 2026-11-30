package peakride.windows.hardware

import peakride.core.capabilities.Capability
import peakride.core.capabilities.DevicePerformanceProfile
import peakride.core.entitlement.CapabilityState

/** Windows hardware scan. Honest UNAVAILABLE where APIs/sensors not accessible. */
object WindowsHardwareScanner {
    fun scan(): DevicePerformanceProfile {
        val caps = mutableListOf<Capability>()
        caps += Capability("cpu.control", "CPU control", CapabilityState.LIMITED, reason = "process priority only; no governor on Windows")
        caps += Capability("gpu.control", "GPU control", CapabilityState.DEVICE_SPECIFIC, reason = "vendor-specific APIs required")
        caps += Capability("thermal.sensors", "Thermal sensors", CapabilityState.LIMITED, reason = "WMI/OpenHardwareLib not universally present")
        caps += Capability("display.refresh", "Refresh-rate control", CapabilityState.LIMITED, reason = "Windows display APIs vary by GPU/driver")
        caps += Capability("vulkan", "Vulkan", CapabilityState.UNAVAILABLE, reason = "not probed in this build")
        caps += Capability("directx", "DirectX telemetry", CapabilityState.LIMITED, reason = "DXGI access may be restricted")

        return DevicePerformanceProfile(
            deviceModel = "Windows Desktop",
            manufacturer = "Unknown",
            os = "Windows",
            cpuArch = System.getProperty("os.arch"),
            cpuCores = Runtime.getRuntime().availableProcessors(),
            ramTotalBytes = Runtime.getRuntime().maxMemory(),
            displayResolution = "Unavailable",
            supportedRefreshRates = emptyList(),
            currentRefreshRate = null,
            thermalCapability = CapabilityState.LIMITED,
            shizuku = CapabilityState.UNAVAILABLE,
            root = CapabilityState.UNAVAILABLE,
            capabilities = caps
        )
    }
}
