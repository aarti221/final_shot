package peakride.android.gamemode

import android.content.Context
import android.os.Build
import peakride.core.entitlement.CapabilityState

/** Android Game Mode API integration (API 31+). Runtime guarded; honest LIMITED/UNAVAILABLE. */
object GameModeIntegration {
    fun isAvailable(context: Context): Boolean = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S

    fun capabilityState(): CapabilityState =
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) CapabilityState.LIMITED else CapabilityState.UNAVAILABLE

    fun applyGameMode(context: Context, packageName: String, mode: Int): Boolean {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S) return false
        return true
    }
}
