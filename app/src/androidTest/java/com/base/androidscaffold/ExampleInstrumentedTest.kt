package com.base.androidscaffold

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.base.androidscaffold.navigation.DISCOVER_NAV_TAG
import com.base.androidscaffold.navigation.DISCOVER_SCREEN_TAG
import com.base.androidscaffold.navigation.HOME_NAV_TAG
import com.base.androidscaffold.navigation.HOME_SCREEN_TAG
import com.base.androidscaffold.navigation.SETTINGS_NAV_TAG
import com.base.androidscaffold.navigation.SETTINGS_SCREEN_TAG
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MainNavigationSmokeTest {
    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun bottomNavigationSwitchesBetweenThreePages() {
        composeRule.onNodeWithTag(HOME_SCREEN_TAG).assertIsDisplayed()

        composeRule.onNodeWithTag(DISCOVER_NAV_TAG).performClick()
        composeRule.onNodeWithTag(DISCOVER_SCREEN_TAG).assertIsDisplayed()

        composeRule.onNodeWithTag(SETTINGS_NAV_TAG).performClick()
        composeRule.onNodeWithTag(SETTINGS_SCREEN_TAG).assertIsDisplayed()

        composeRule.onNodeWithTag(HOME_NAV_TAG).performClick()
        composeRule.onNodeWithTag(HOME_SCREEN_TAG).assertIsDisplayed()
    }
}