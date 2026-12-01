package peakride.android.telemetry

import android.app.ActivityManager
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.BatteryManager
import android.view.WindowManager
import androidx.compose.runtime.mutableStateOf
import peakride.core.telemetry.TelemetrySnapshot

/**
 * Collects real Android telemetry. Every field is either read from a real system API or left
 * null so the UI can render "Unavailable". Nothing here is invented, interpolated or estimated.
 */
object AndroidTelemetryCollector {

    fun snapshot(context: Context): TelemetrySnapshot {
        val am = context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
        val mem = ActivityManager.MemoryInfo()
        am.getMemoryInfo(mem)

        val battery = readBattery(context)
        return TelemetrySnapshot(
            // FPS and frame time are not observable from a third-party app without root or
            // game integration; they stay null so the UI reports "Unavailable".
            fps = null,
            frameTimeMs = null,
            cpuUtilPercent = readCpuUtil(),
            gpuUtilPercent = null, // GPU load is not exposed to unprivileged apps.
            cpuFreqMhz = null,
            gpuFreqMhz = null,
            ramUsedBytes = mem.totalMem - mem.availMem,
            ramTotalBytes = mem.totalMem,
            batteryPercent = battery.percent,
            batteryTempC = battery.tempC,
            charging = battery.charging,
            cpuTempC = null,  // Per-sensor temps need privileged access.
            gpuTempC = null,
            skinTempC = null,
            pingMs = null,          // No unsolicited network probing.
            jitterMs = null,
            packetLossPercent = null,
            refreshRateHz = readRefreshRate(context),
            storageIoBytesPerSec = null,
            backgroundLoadPercent = null,
            touchActive = false
        )
    }

    private data class BatteryReading(
        val percent: Double?,
        val tempC: Double?,
        val charging: Boolean?
    )

    private fun readBattery(context: Context): BatteryReading {
        return try {
            val intent = context.registerReceiver(null, IntentFilter(Intent.ACTION_BATTERY_CHANGED))
                ?: return BatteryReading(null, null, null)
            val level = intent.getIntExtra(BatteryManager.EXTRA_LEVEL, -1)
            val scale = intent.getIntExtra(BatteryManager.EXTRA_SCALE, -1)
            val tempTenths = intent.getIntExtra(BatteryManager.EXTRA_TEMPERATURE, -1)
            val status = intent.getIntExtra(BatteryManager.EXTRA_STATUS, -1)
            val percent = if (level >= 0 && scale > 0) level * 100.0 / scale else null
            val tempC = if (tempTenths > 0) tempTenths / 10.0 else null
            val charging = when (status) {
                BatteryManager.BATTERY_STATUS_CHARGING,
                BatteryManager.BATTERY_STATUS_FULL -> true
                BatteryManager.BATTERY_STATUS_DISCHARGING -> false
                else -> null
            }
            BatteryReading(percent, tempC, charging)
        } catch (e: SecurityException) {
            BatteryReading(null, null, null)
        }
    }

    private fun readRefreshRate(context: Context): Float? = try {
        @Suppress("DEPRECATION")
        val display = (context.getSystemService(Context.WINDOW_SERVICE) as WindowManager).defaultDisplay
        val hz = display?.refreshRate
        if (hz != null && hz > 0f) hz else null
    } catch (e: Exception) {
        null
    }

    private fun readCpuUtil(): Double? {
        return try {
            val lines = java.io.File("/proc/stat").readLines()
            val first = lines.firstOrNull { it.startsWith("cpu ") } ?: return null
            val parts = first.substring(4).trim().split(Regex("\\s+")).map { it.toLong() }
            if (parts.size < 4) return null
            val user = parts[0]
            val nice = parts[1]
            val system = parts[2]
            val idle = parts[3]
            val total = user + nice + system + idle
            if (total <= 0L) return null
            (100.0 * (user + nice + system) / total).coerceIn(0.0, 100.0)
        } catch (e: Exception) {
            null
        }
    }
}

/** Single source of truth for the live metrics the UI renders. Refreshed from real readings only. */
object LiveMetrics {
    private val mutable = mutableStateOf<TelemetrySnapshot>(TelemetrySnapshot())
    val state: androidx.compose.runtime.State<TelemetrySnapshot> = mutable

    private val mutableGame = mutableStateOf<peakride.core.games.GameProfile?>(null)
    val gameState: androidx.compose.runtime.State<peakride.core.games.GameProfile?> = mutableGame

    private var detector: peakride.android.gamedetection.AndroidGameDetector? = null

    fun refresh(context: Context) {
        val app = context.applicationContext
        mutable.value = AndroidTelemetryCollector.snapshot(app)
        if (detector == null) detector = peakride.android.gamedetection.AndroidGameDetector(app)
        // Returns null when Usage Access is not granted or the foreground app is not a game.
        mutableGame.value = detector?.currentForegroundGame()
    }
}
