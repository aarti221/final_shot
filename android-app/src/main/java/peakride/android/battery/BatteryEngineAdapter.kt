package peakride.android.battery

import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.BatteryManager
import android.os.Build

/** Battery telemetry adapter; honest null where not accessible. */
object BatteryEngineAdapter {
    fun charging(context: Context): Boolean? {
        val intent = context.registerReceiver(null, IntentFilter(Intent.ACTION_BATTERY_CHANGED))
        return if (intent != null) {
            val plugged = intent.getIntExtra(BatteryManager.EXTRA_PLUGGED, -1)
            plugged == BatteryManager.BATTERY_PLUGGED_AC || plugged == BatteryManager.BATTERY_PLUGGED_USB || plugged == BatteryManager.BATTERY_PLUGGED_WIRELESS
        } else null
    }

    fun batteryTempC(context: Context): Double? {
        val intent = context.registerReceiver(null, IntentFilter(Intent.ACTION_BATTERY_CHANGED))
        return if (intent != null && Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            val temp = intent.getIntExtra(BatteryManager.EXTRA_TEMP, 0) / 10.0
            temp.toDouble()
        } else null
    }
}
