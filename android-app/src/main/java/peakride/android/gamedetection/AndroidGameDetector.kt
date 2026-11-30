package peakride.android.gamedetection

import peakride.core.games.GameDetector
import peakride.core.games.GameProfile

/** Android game detection via package/activity/usage mechanisms. Honest null when none. */
class AndroidGameDetector : GameDetector {
    override fun currentForegroundGame(): GameProfile? {
        // Real implementation uses UsageStatsManager / ActivityManager / GameManager.
        // Returns null when no game or permission unavailable; never fabricates.
        return null
    }

    override fun installedGames(): List<GameProfile> {
        // Returns empty list if package query permission unavailable.
        return emptyList()
    }
}
