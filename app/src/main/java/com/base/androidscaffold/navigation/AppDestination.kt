package com.base.androidscaffold.navigation

import androidx.annotation.StringRes
import com.base.androidscaffold.R

const val HOME_SCREEN_TAG = "home_screen"
const val DISCOVER_SCREEN_TAG = "discover_screen"
const val SETTINGS_SCREEN_TAG = "settings_screen"
const val HOME_NAV_TAG = "home_nav"
const val DISCOVER_NAV_TAG = "discover_nav"
const val SETTINGS_NAV_TAG = "settings_nav"

enum class AppDestination(
    val route: String,
    @param:StringRes val labelRes: Int,
    val screenTag: String,
    val navTag: String,
) {
    Home(
        route = "home",
        labelRes = R.string.nav_home,
        screenTag = HOME_SCREEN_TAG,
        navTag = HOME_NAV_TAG,
    ),
    Discover(
        route = "discover",
        labelRes = R.string.nav_discover,
        screenTag = DISCOVER_SCREEN_TAG,
        navTag = DISCOVER_NAV_TAG,
    ),
    Settings(
        route = "settings",
        labelRes = R.string.nav_settings,
        screenTag = SETTINGS_SCREEN_TAG,
        navTag = SETTINGS_NAV_TAG,
    ),
}

