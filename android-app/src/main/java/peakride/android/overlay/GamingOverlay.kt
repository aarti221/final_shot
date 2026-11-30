package peakride.android.overlay

import peakride.core.entitlement.FeatureId
import peakride.core.entitlement.EntitlementManager

/** Lightweight gaming overlay. Minimal perf impact; auto-reduces under load. */
class GamingOverlay(private val entitlements: EntitlementManager) {
    val isEnabled = false // OFF by default; user enables
    val metrics = listOf("FPS", "Frame Time", "CPU", "GPU", "RAM", "Temp", "Battery", "Ping", "Refresh")
    var position = "Top-right" // Top-left / Top-right / Bottom-left / Bottom-right / Custom
    var opacity = 0.85f
    var size = "Medium" // Small / Medium / Large

    fun canShow(metric: String): Boolean = entitlements.canUse(FeatureId.BASIC_OVERLAY)

    fun toggle(enabled: Boolean) {
        // Requires overlay permission; verified elsewhere.
    }
}
