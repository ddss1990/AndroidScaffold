package com.base.androidscaffold

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextContains
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.base.androidscaffold.ui.screens.HOME_APP_STATUS_TAG
import com.base.androidscaffold.ui.screens.HOME_MAIN_STATUS_TAG
import org.junit.Test
import org.junit.Rule
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MainActivitySmokeTest {
    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun rendersKoinBackedScreenAndRespondsToClicks() {
        val incrementLabel = composeRule.activity.getString(R.string.increment)
        val trackEventLabel = composeRule.activity.getString(R.string.track_app_event)

        composeRule.onNodeWithText(incrementLabel).assertIsDisplayed()
        composeRule.onNodeWithText(trackEventLabel).assertIsDisplayed()

        composeRule.waitUntil(timeoutMillis = 5_000) {
            runCatching {
                composeRule.onNodeWithTag(HOME_MAIN_STATUS_TAG).assertTextContains("loaded=true")
            }.isSuccess
        }

        composeRule.onNodeWithTag(HOME_MAIN_STATUS_TAG).assertTextContains("Koin + Repository injection")
        composeRule.onNodeWithTag(HOME_MAIN_STATUS_TAG).assertTextContains("counter=0")
        composeRule.onNodeWithTag(HOME_APP_STATUS_TAG).assertTextContains("DemoApplication")
        composeRule.onNodeWithTag(HOME_APP_STATUS_TAG).assertTextContains("appEvents=0")

        composeRule.onNodeWithText(incrementLabel).performClick()
        composeRule.onNodeWithText(trackEventLabel).performClick()

        composeRule.onNodeWithTag(HOME_MAIN_STATUS_TAG).assertTextContains("counter=2")
        composeRule.onNodeWithTag(HOME_APP_STATUS_TAG).assertTextContains("appEvents=1")
    }
}
