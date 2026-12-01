package peakride.android.ui.screens.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import peakride.android.ui.tokens.PeakTokens
import peakride.android.ui.tokens.PeakTokens.Color
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Circle
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@Composable
fun SettingsHub(modifier: Modifier = Modifier, onOpenCategory: (String) -> Unit = {}) {
    Column(modifier = modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp)) {
        Text("SETTINGS", style = MaterialTheme.typography.headlineSmall.copy(
            fontSize = PeakTokens.Type.Headline, color = Color.AccentPrimary, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
        ))
        Spacer(modifier = Modifier.height(PeakTokens.Spacing.Lg))
        val categories = listOf(
            "Account & Profile" to "Profile, avatar, preferences, redeem coupon",
            "Device" to "Processor, GPU, RAM, display, battery, diagnostics",
            "Adaptive Engine" to "Bottleneck detection, optimization, rollback, learning",
            "Display & Smoothness" to "Refresh rate, frame pacing, animation quality",
            "Performance" to "CPU/GPU/I-O optimization with capability status",
            "Thermal & Battery" to "Thermal protection, Cooler Mode, battery-aware",
            "Memory" to "RAM/zRAM awareness, background workload management",
            "Games" to "Auto-detect, profiles, launch optimization",
            "Overlay" to "Gaming HUD metrics, position, opacity, glass style",
            "Input" to "Controller, keyboard→touch, mouse→touch",
            "Network" to "Ping, jitter, packet loss, stability alerts",
            "Call Mode" to "Gaming call handling (opt-in)",
            "Visual Lab" to "Glass, color, background, particles, motion, HUD",
            "Permissions" to "Overlay, usage access, notifications, Shizuku, root",
            "Privacy & Security" to "Local telemetry, crash reports, data export",
            "Notifications" to "Performance, thermal, session alerts",
            "Data & Storage" to "Cache, export, delete history, reset",
            "Advanced" to "Capability matrix, simulation, debug telemetry",
            "About" to "Version, licenses, privacy, terms, changelog"
        )
        for ((title, desc) in categories) {
            SettingCategoryCard(title = title, description = desc, onClick = { onOpenCategory(title) })
        }
    }
}

@Composable
private fun SettingCategoryCard(title: String, description: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp).clickable(onClick = onClick),
        colors = androidx.compose.material3.CardDefaults.cardColors(containerColor = Color.SurfaceGlassLight),
        border = BorderStroke(1.dp, Color.GlassBorder)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween
        ) {
            Column {
                Text(text = title, style = MaterialTheme.typography.titleMedium.copy(
                    color = Color.TextPrimary
                ))
                Text(text = description, style = MaterialTheme.typography.bodySmall.copy(
                    color = Color.TextSecondary
                ))
            }
            androidx.compose.material3.IconButton(onClick = onClick) {
                androidx.compose.material3.Icon(
                    imageVector = androidx.compose.material.icons.Icons.Filled.ChevronRight,
                    contentDescription = null,
                    tint = Color.TextMuted
                )
            }
        }
    }
}

/** BorderStroke helper for Card border param. */
private fun BorderStroke(width: androidx.compose.ui.unit.Dp, color: androidx.compose.ui.graphics.Color) =
    androidx.compose.foundation.BorderStroke(width, color)
