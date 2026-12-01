package peakride.android.telemetry

import android.app.ActivityManager
import android.content.Context
import android.os.Build
import android.os.Process
import peakride.core.telemetry.TelemetrySnapshot
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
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
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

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
