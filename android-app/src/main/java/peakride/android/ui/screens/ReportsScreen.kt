package peakride.android.ui.screens

import android.content.Context
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import peakride.android.session.SessionStore
import peakride.android.ui.tokens.PeakTokens
import peakride.android.ui.tokens.PeakTokens.Color
import peakride.core.report.SessionReport

@Composable
fun ReportsScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val reports = remember(context) { SessionStore.load(context) }
    var selected by remember { mutableStateOf<SessionReport?>(null) }

    if (selected != null) {
        Column(modifier = modifier.fillMaxSize().padding(16.dp)) {
            Text(
                "BACK",
                style = MaterialTheme.typography.bodySmall.copy(color = Color.AccentPrimary),
                modifier = Modifier.clickable { selected = null }.padding(bottom = 12.dp)
            )
            FullSessionReport(report = selected)
        }
    } else {
        SessionReportsScreen(modifier = modifier, reports = reports, onOpen = { selected = it })
    }
}
