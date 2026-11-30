package peakride.android.telemetry

import android.app.ActivityManager
import android.content.Context
import android.os.Build
import android.os.Process
import peakride.core.telemetry.TelemetrySnapshot

/** Collects real Android telemetry; null where API/sensor not accessible. */
object AndroidTelemetryCollector {
    fun snapshot(context: Context): TelemetrySnapshot {
        val am = context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
        val mem = ActivityManager.MemoryInfo(); am.getMemoryInfo(mem)
        val cpu = readCpuUtil()
        return TelemetrySnapshot(
            fps = null, // frame-time requires game integration / Choreographer callbacks
            frameTimeMs = null,
            cpuUtilPercent = cpu,
            gpuUtilPercent = null, // GPU UI thread not exposed without game integration
            cpuFreqMhz = null,
            gpuFreqMhz = null,
            ramUsedBytes = mem.totalMem - mem.availMem,
            ramTotalBytes = mem.totalMem,
            batteryPercent = null, // via BatteryEngineAdapter
            batteryTempC = null,   // via BatteryEngineAdapter
            charging = null,
            cpuTempC = null,       // thermal zones API 29+ guarded
            gpuTempC = null,
            skinTempC = null,
            pingMs = null,
            jitterMs = null,
            packetLossPercent = null,
            refreshRateHz = null,
            storageIoBytesPerSec = null,
            backgroundLoadPercent = null,
            touchActive = false
        )
    }

    private fun readCpuUtil(): Double? {
        // Read /proc/stat for CPU usage; return null on any failure (honest).
        return try {
            val lines = java.io.File("/proc/stat").readLines()
            val first = lines.firstOrNull { it.startsWith("cpu ") } ?: return null
            val parts = first.substring(4).trim().split(Regex("\\s+")).map { it.toLong() }
            if (parts.size < 4) return null
            val user = parts[0]; val nice = parts[1]; val system = parts[2]; val idle = parts[3]
            val total = user + nice + system + idle
            val used = user + nice + system
            (100.0 * used / total).coerceIn(0.0, 100.0)
        } catch (e: Exception) {
            null
        }
    }
}
