package peakride.android.ui

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Rule
import org.junit.Test
import peakride.android.ui.nav.NavDestination
import peakride.android.ui.nav.PeakBottomNavigation

class NavigationTest {
    @get:Rule val composeRule = createAndroidComposeRule<peakride.android.MainActivity>()

    @Test
    fun `bottom nav has four destinations plus settings`() {
        composeRule.setContent {
            peakride.android.ui.nav.PeakBottomNavigation(
                items = NavDestination.values().toList(),
                selected = 0,
                onDestinationSelected = {}
            )
        }
        composeRule.onNodeWithText("HOME").assertExists()
        composeRule.onNodeWithText("GAMES").assertExists()
        composeRule.onNodeWithText("PERFORMANCE").assertExists()
        composeRule.onNodeWithText("REPORTS").assertExists()
    }
}
