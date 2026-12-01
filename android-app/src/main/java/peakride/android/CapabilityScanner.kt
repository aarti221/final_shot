package peakride.android

import android.app.ActivityManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.BatteryManager
import android.os.Build
import android.os.PowerManager
import android.util.DisplayMetrics
import android.view.Display
import android.view.WindowManager
import peakride.core.capabilities.Capability
import peakride.core.capabilities.DevicePerformanceProfile
import peakride.core.entitlement.CapabilityState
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

/** Real Android capability scan. Runtime guards; honest UNAVAILABLE; no fabricated data. */
object CapabilityScanner {
    fun scan(context: Context): DevicePerformanceProfile {
        val caps = mutableListOf<Capability>()
        // hardware
        val pm = context.packageManager
        val hasVulkan = pm.hasSystemFeature(PackageManager.FEATURE_VULKAN_HARDWARE_VERSION) ||
            pm.hasSystemFeature("android.hardware.vulkan.version")
        caps += Capability("graphics.vulkan", "Vulkan", if (hasVulkan) CapabilityState.SUPPORTED else CapabilityState.UNAVAILABLE)
        caps += Capability("graphics.opengles", "OpenGL ES", CapabilityState.SUPPORTED, Build.VERSION.SDK_INT.toString())
        // Game Mode API (Android 12+/API31); runtime check, never assume
        val gameModeSupported = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S
        caps += Capability("gamemode", "Android Game Mode", if (gameModeSupported) CapabilityState.LIMITED else CapabilityState.UNAVAILABLE, reason = "Game Mode API requires API 31+; OEM may restrict")
        // thermal (API 29+)
        val thermalCap = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) CapabilityState.SUPPORTED else CapabilityState.UNAVAILABLE
        caps += Capability("thermal", "Thermal status", thermalCap, reason = "PowerManager.getCurrentThermalStatus requires API 29+")
        // display
        val wm = context.getSystemService(Context.WINDOW_SERVICE) as WindowManager
        val display: Display = wm.defaultDisplay
        val metrics = DisplayMetrics(); @Suppress("DEPRECATION") display.getRealMetrics(metrics)
        val resolution = "${metrics.widthPixels} x ${metrics.heightPixels}"
        val rates = mutableListOf<Float>()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            display.supportedModes?.forEach { rates.add(it.refreshRate) }
        } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            @Suppress("DEPRECATION") display.supportedRefreshRates?.forEach { rates.add(it) }
        }
        if (rates.isEmpty()) @Suppress("DEPRECATION") rates.add(display.refreshRate)
        val current = @Suppress("DEPRECATION") display.refreshRate
        val refreshCap = if (rates.size > 1) CapabilityState.SUPPORTED else CapabilityState.LIMITED
        caps += Capability("display.refresh", "Refresh-rate control", refreshCap, reason = "OEM/API may restrict actual switching; only supported rates offered")
        // RAM
        val am = context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
        val memInfo = ActivityManager.MemoryInfo(); am.getMemoryInfo(memInfo)
        // battery
        val bm = context.getSystemService(Context.BATTERY_SERVICE) as BatteryManager
        val battTempRaw = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            bm.getIntProperty(BatteryManager.BATTERY_PROPERTY_CURRENT_NOW); -1
        } else -1
        // Shizuku/root: honest, no fake
        caps += Capability("shizuku", "Shizuku", CapabilityState.UNAVAILABLE, reason = "not connected in this build; verify Shizuku service when integrated")
        caps += Capability("root", "Root", CapabilityState.UNAVAILABLE, reason = "not required; optional and verified separately")
        // permissions are separate and verified elsewhere
        return DevicePerformanceProfile(
            deviceModel = Build.MODEL ?: "Unavailable",
            manufacturer = Build.MANUFACTURER ?: "Unavailable",
            os = "Android ${Build.VERSION.RELEASE ?: "?"}",
            apiLevel = Build.VERSION.SDK_INT,
            cpuArch = Build.SUPPORTED_ABIS?.firstOrNull() ?: "Unavailable",
            cpuCores = Runtime.getRuntime().availableProcessors(),
            ramTotalBytes = memInfo.totalMem,
            displayResolution = resolution,
            supportedRefreshRates = rates.distinct().sorted(),
            currentRefreshRate = current,
            thermalCapability = thermalCap,
            shizuku = CapabilityState.UNAVAILABLE,
            root = CapabilityState.UNAVAILABLE,
            capabilities = caps
        )
    }
}
