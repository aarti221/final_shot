package peakride.core.entitlement

/** Capability state for any feature/subsystem. Never fake. */
enum class CapabilityState {
    SUPPORTED, LIMITED, UNAVAILABLE, REQUIRE_SHIZUKU, REQUIRE_ROOT, REQUIRES_PERMISSION, REQUIRES_ADMIN, DEVICE_SPECIFIC, OEM_SPECIFIC, WINDOWS_ONLY, FAILED, ROLLED_BACK
}

/** Every premium feature registers here. */
enum class FeatureId(val title: String, val gated: Boolean = true) {
    BASIC_DIAGNOSTICS("Basic Diagnostics", gated = false),
    BASIC_OVERLAY("Basic Overlay"),
    ADVANCED_OVERLAY("Advanced Overlay"),
    SHIZUKU_OPTIMIZATION("Shizuku Optimization"),
    MAXIMUM_PERFORMANCE("Maximum Performance Engine"),
    ADVANCED_MEMORY_ENGINE("Advanced Memory Engine"),
    ADVANCED_THERMAL_ENGINE("Advanced Thermal Engine"),
    ADVANCED_REPORTS("Advanced Reports"),
    LEARNING_ENGINE("Learning Engine"),
    VISUAL_LAB_PRO("Visual Lab Pro"),
    WINDOWS_ADVANCED_OPTIMIZATION("Windows Advanced Optimization"),
    // safety features are never paywalled
    THERMAL_PROTECTION("Thermal Protection", gated = false),
    ROLLBACK("Rollback", gated = false),
    ESSENTIAL_TELEMETRY("Essential Telemetry", gated = false),
    BASIC_THERMAL("Basic Thermal Monitoring", gated = false);

    companion object { val SAFETY: Set<FeatureId> = values().filter { !it.gated }.toSet() }
}

/** Subscription lifecycle. */
enum class SubscriptionState { ACTIVE, EXPIRED, CANCELLED, GRACE_PERIOD, TRIAL, REFUNDED, UNKNOWN }

/** Entitlement tiers. */
enum class Plan(val rank: Int) { FREE(0), PRO(1), ULTIMATE(2), OWNER(3) }

/** A single entitlement grant. */
data class Entitlement(
    val plan: Plan,
    val state: SubscriptionState,
    val source: String, // "subscription" | "coupon" | "owner"
    val validUntil: Long? = null, // epoch ms; null = permanent while active
    val features: Set<FeatureId> = emptySet()
)

/** Centralized resolution. No scattered subscription checks. */
class EntitlementManager(private val entitlements: List<Entitlement> = emptyList()) {
    fun plan(): Plan = active().maxOfOrNull { it.plan } ?: Plan.FREE
    fun canUse(featureId: FeatureId): Boolean {
        if (!featureId.gated) return true // safety never paywalled
        val p = plan()
        if (p == Plan.OWNER) return true
        if (featureId in FeatureId.SAFETY) return true
        // Pro/Ultimate unlock advanced; basic always available
        if (p == Plan.ULTIMATE || p == Plan.PRO) return true
        return active().any { featureId in it.features }
    }
    private fun active(): List<Entitlement> = entitlements.filter { it.state == SubscriptionState.ACTIVE || it.state == SubscriptionState.GRACE_PERIOD || it.state == SubscriptionState.TRIAL }
}
