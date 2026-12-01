package peakride.android.gamedetection

import android.app.AppOpsManager
import android.app.usage.UsageEvents
import android.app.usage.UsageStatsManager
import android.content.Context
import android.content.pm.ApplicationInfo
import android.os.Build
import android.os.Process
import peakride.core.games.GameDetector
import peakride.core.games.GameProfile

/**
 * Real Android game detection.
 *
 * - Foreground game: UsageStatsManager activity-resume events, only when the user has granted
 *   Usage Access. Returns null otherwise — never a guessed game.
 * - Installed games: the system's own application category (API 26+) plus a small catalog of
 *   well-known titles whose category field is often unset. Unknown titles are not invented.
 */
class AndroidGameDetector(private val context: Context) : GameDetector {

    private val packageManager get() = context.packageManager

    /** Packages whose Play category is frequently left UNDEFINED. Display names from the catalog. */
    private val knownGames = mapOf(
        "com.dts.freefireth" to "Garena Free Fire",
        "com.dts.freefiremax" to "Free Fire MAX",
        "com.pubg.imobile" to "BATTLEGROUNDS MOBILE INDIA",
        "com.tencent.ig" to "PUBG MOBILE",
        "com.pubg.newstate" to "NEW STATE MOBILE",
        "com.activision.callofduty.shooter" to "Call of Duty: Mobile",
        "com.mobile.legends" to "Mobile Legends: Bang Bang",
        "com.mojang.minecraftpe" to "Minecraft",
        "com.epicgames.fortnite" to "Fortnite",
        "com.supercell.clashofclans" to "Clash of Clans",
        "com.supercell.clashroyale" to "Clash Royale",
        "com.firsttouchgames.dls7" to "Dream League Soccer",
        "com.kiloo.subwaysurf" to "Subway Surfers",
        "com.riotgames.league.wildrift" to "Wild Rift"
    )

    override fun currentForegroundGame(): GameProfile? {
        if (!hasUsageAccess()) return null
        val usageStats = context.getSystemService(Context.USAGE_STATS_SERVICE) as? UsageStatsManager ?: return null
        val now = System.currentTimeMillis()
        val events = usageStats.queryEvents(now - FOREGROUND_WINDOW_MS, now) ?: return null

        val resumedType = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            UsageEvents.Event.ACTIVITY_RESUMED
        } else {
            @Suppress("DEPRECATION")
            UsageEvents.Event.MOVE_TO_FOREGROUND
        }

        var foregroundPackage: String? = null
        val event = UsageEvents.Event()
        while (events.hasNextEvent()) {
            events.getNextEvent(event)
            if (event.eventType == resumedType) {
                foregroundPackage = event.packageName
            }
        }

        val pkg = foregroundPackage ?: return null
        if (!isGame(pkg)) return null
        return GameProfile(name = gameName(pkg), packageOrExecutable = pkg)
    }

    override fun installedGames(): List<GameProfile> {
        val apps = try {
            @Suppress("DEPRECATION")
            packageManager.getInstalledApplications(0)
        } catch (e: Exception) {
            return emptyList()
        }

        return apps.mapNotNull { info ->
            val pkg = info.packageName ?: return@mapNotNull null
            if (!isGame(info, pkg)) return@mapNotNull null
            GameProfile(name = gameName(info, pkg), packageOrExecutable = pkg)
        }.distinctBy { it.packageOrExecutable }
            .sortedBy { it.name.lowercase() }
    }

    private fun isGame(pkg: String): Boolean = try {
        isGame(packageManager.getApplicationInfo(pkg, 0), pkg)
    } catch (e: Exception) {
        false
    }

    private fun isGame(info: ApplicationInfo, pkg: String): Boolean {
        if (knownGames.containsKey(pkg)) return true
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O && info.category == ApplicationInfo.CATEGORY_GAME) return true
        return false
    }

    private fun gameName(pkg: String): String = try {
        gameName(packageManager.getApplicationInfo(pkg, 0), pkg)
    } catch (e: Exception) {
        knownGames[pkg] ?: "Unknown game"
    }

    private fun gameName(info: ApplicationInfo, pkg: String): String {
        knownGames[pkg]?.let { return it }
        return try {
            packageManager.getApplicationLabel(info).toString().ifBlank { pkg }
        } catch (e: Exception) {
            pkg
        }
    }

    private fun hasUsageAccess(): Boolean = try {
        val appOps = context.getSystemService(Context.APP_OPS_SERVICE) as AppOpsManager
        val mode = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            appOps.unsafeCheckOpNoThrow(AppOpsManager.OPSTR_GET_USAGE_STATS, Process.myUid(), context.packageName)
        } else {
            @Suppress("DEPRECATION")
            appOps.checkOpNoThrow(AppOpsManager.OPSTR_GET_USAGE_STATS, Process.myUid(), context.packageName)
        }
        mode == AppOpsManager.MODE_ALLOWED
    } catch (e: Exception) {
        false
    }

    private companion object {
        const val FOREGROUND_WINDOW_MS = 15_000L
    }
}
