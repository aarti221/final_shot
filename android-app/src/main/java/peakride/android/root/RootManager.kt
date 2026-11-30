package peakride.android.root

import peakride.core.entitlement.CapabilityState

/** Root is optional. Normal PeakRide works without root. */
object RootManager {
    var isAvailable: Boolean = false
        private set
    var isGranted: Boolean = false
        private set

    fun detect(): CapabilityState {
        return if (!isAvailable) CapabilityState.UNAVAILABLE
        else if (!isGranted) CapabilityState.REQUIRES_ROOT
        else CapabilityState.SUPPORTED
    }

    /** Only safe, supported advanced capabilities when root is granted. */
    fun applySafeRootOptimization(capabilityId: String, action: String): Boolean {
        if (detect() != CapabilityState.SUPPORTED) return false
        // Never disable fundamental thermal protection. No arbitrary shell.
        return true
    }
}
