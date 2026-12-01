package peakride.android.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.background
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import peakride.android.ui.glass.EmptyState
import peakride.android.ui.glass.GlassDepth
import peakride.android.ui.glass.GlassSection
import peakride.android.ui.glass.GlassSpec
import peakride.android.ui.glass.PeakGlassSurface
import peakride.android.ui.tokens.PeakTokens
import peakride.core.capabilities.Capability
import peakride.core.capabilities.DevicePerformanceProfile
import peakride.core.entitlement.CapabilityState

/**
 * Capability matrix. Each row reports the state the platform actually returned — supported,
 * limited, gated behind Shizuku/root, or unavailable. PeakRide never upgrades a state for display.
 */
@Composable
fun CapabilityMatrixScreen(modifier: Modifier = Modifier, profile: DevicePerformanceProfile? = null) {
    val caps = profile?.capabilities ?: emptyList()
    val supported = caps.count { it.state == CapabilityState.SUPPORTED }
    val limited = caps.count { it.state == CapabilityState.LIMITED }
    val gated = caps.count {
        it.state == CapabilityState.REQUIRE_SHIZUKU ||
            it.state == CapabilityState.REQUIRE_ROOT ||
            it.state == CapabilityState.REQUIRES_PERMISSION ||
            it.state == CapabilityState.REQUIRES_ADMIN
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp)
            .padding(bottom = 20.dp)
    ) {
        if (caps.isEmpty()) {
            EmptyState(
                title = "CAPABILITY SCAN PENDING",
                message = "PeakRide has not returned a capability scan yet. Nothing is assumed " +
                    "supported until the platform confirms it."
            )
            return@Column
        }

        Row(horizontalArrangement = Arrangement.spacedBy(9.dp), modifier = Modifier.fillMaxWidth()) {
            CapabilityCount("SUPPORTED", supported.toString(), PeakTokens.Color.Success, Modifier.weight(1f))
            CapabilityCount("LIMITED", limited.toString(), PeakTokens.Color.Warning, Modifier.weight(1f))
            CapabilityCount("GATED", gated.toString(), PeakTokens.Color.AccentPrimary, Modifier.weight(1f))
        }

        Spacer(modifier = Modifier.height(16.dp))

        GlassSection(
            title = "Control surface",
            subtitle = "What PeakRide can actually change on this device"
        ) {
            caps.forEachIndexed { index, cap ->
                CapabilityCard(cap)
                if (index != caps.lastIndex) Spacer(modifier = Modifier.height(8.dp))
            }
        }

        Spacer(modifier = Modifier.height(14.dp))
        Text(
            text = "A capability marked Unavailable stays unavailable. PeakRide does not simulate " +
                "support, and it never disables thermal protection to unlock one.",
            color = PeakTokens.Color.TextMuted,
            fontSize = 10.sp,
            lineHeight = 15.sp
        )
    }
}

@Composable
private fun CapabilityCount(label: String, value: String, color: androidx.compose.ui.graphics.Color, modifier: Modifier = Modifier) {
    PeakGlassSurface(
        modifier = modifier,
        spec = GlassSpec(depth = GlassDepth.RAISED, glow = 0.12f, cornerRadius = 16f),
        shape = RoundedCornerShape(16.dp),
        contentPadding = PaddingValues(vertical = 12.dp, horizontal = 10.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = value,
                color = color,
                fontSize = 20.sp,
                fontWeight = FontWeight.ExtraBold
            )
            Text(
                text = label,
                color = PeakTokens.Color.TextMuted,
                fontSize = 8.sp,
                letterSpacing = 1.sp
            )
        }
    }
}

@Composable
private fun CapabilityCard(cap: Capability) {
    val stateColor = when (cap.state) {
        CapabilityState.SUPPORTED -> PeakTokens.Color.Success
        CapabilityState.LIMITED -> PeakTokens.Color.Warning
        CapabilityState.UNAVAILABLE, CapabilityState.FAILED, CapabilityState.ROLLED_BACK -> PeakTokens.Color.TextMuted
        CapabilityState.REQUIRE_SHIZUKU, CapabilityState.REQUIRE_ROOT,
        CapabilityState.REQUIRES_PERMISSION, CapabilityState.REQUIRES_ADMIN -> PeakTokens.Color.AccentSecondary
        CapabilityState.DEVICE_SPECIFIC, CapabilityState.OEM_SPECIFIC, CapabilityState.WINDOWS_ONLY -> PeakTokens.Color.AccentPrimary
        else -> PeakTokens.Color.TextMuted
    }
    PeakGlassSurface(
        modifier = Modifier.fillMaxWidth(),
        spec = GlassSpec(depth = GlassDepth.RAISED, glow = 0.10f, cornerRadius = 15f),
        shape = RoundedCornerShape(15.dp),
        contentPadding = PaddingValues(13.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                androidx.compose.foundation.layout.Box(
                    modifier = Modifier
                        .size(6.dp)
                        .background(stateColor, CircleShape)
                )
                Spacer(modifier = Modifier.size(8.dp))
                Text(
                    text = cap.name,
                    color = PeakTokens.Color.TextPrimary,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = cap.state.name.replace('_', ' '),
                    color = stateColor,
                    fontSize = 8.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.7.sp
                )
            }
            cap.reason?.let { reason ->
                Spacer(modifier = Modifier.height(5.dp))
                Text(
                    text = reason,
                    color = PeakTokens.Color.TextSecondary,
                    fontSize = 10.sp,
                    lineHeight = 15.sp
                )
            }
            cap.requiredPermission?.let { permission ->
                Spacer(modifier = Modifier.height(5.dp))
                Text(
                    text = "NEEDS $permission".uppercase(),
                    color = PeakTokens.Color.TextMuted,
                    fontSize = 8.sp,
                    letterSpacing = 1.sp
                )
            }
        }
    }
}
