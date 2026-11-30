package peakride.android

import android.app.Activity
import android.os.Bundle
import android.widget.TextView
import peakride.core.common.Version

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(TextView(this).apply {
            text = "PeakRide ${Version.NAME}"
        })
    }
}
