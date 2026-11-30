package peakride.core.report

data class SessionReport(
    val durationMs: Long, val gameName: String?, val averageFps: Double?, val medianFps: Double?, val minFps: Double?,
    val onePercentLow: Double?, val pointOnePercentLow: Double?, val frameTimeStability: Double?, val majorDrops: Int, val stutterCount: Int,
    val timeBelowTargetMs: Long, val peakTempC: Double?, val avgTempC: Double?, val batteryConsumedPercent: Double?,
    val networkQuality: String, val primaryBottleneck: String, val confidencePercent: Int,
    val optimizationActions: List<String>, val successfulActions: List<String>, val rolledBackActions: List<String>, val performanceScore: Int
)
