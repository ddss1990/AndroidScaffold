package com.base.androidscaffold.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.base.androidscaffold.AppLevelViewModel
import com.base.androidscaffold.DiscoverViewModel
import com.base.androidscaffold.MainViewModel
import com.base.androidscaffold.ui.screens.DiscoverScreen
import com.base.androidscaffold.ui.screens.HomeScreen
import com.base.androidscaffold.ui.screens.SettingsScreen

@Composable
fun AppNavGraph(
    mainViewModel: MainViewModel,
    discoverViewModel: DiscoverViewModel,
    appLevelViewModel: AppLevelViewModel,
    navController: NavHostController = rememberNavController(),
) {
    val currentBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            NavigationBar {
                AppDestination.entries.forEach { destination ->
                    NavigationBarItem(
                        selected = currentRoute == destination.route,
                        onClick = {
                            navController.navigate(destination.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        label = { Text(text = stringResource(destination.labelRes)) },
                        icon = {},
                        modifier = Modifier.testTag(destination.navTag),
                    )
                }
            }
        },
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = AppDestination.Home.route,
        ) {
            composable(AppDestination.Home.route) {
                HomeScreen(
                    mainViewModel = mainViewModel,
                    appLevelViewModel = appLevelViewModel,
                    modifier = Modifier.padding(innerPadding),
                )
            }
            composable(AppDestination.Discover.route) {
                DiscoverScreen(
                    discoverViewModel = discoverViewModel,
                    modifier = Modifier.padding(innerPadding),
                )
            }
            composable(AppDestination.Settings.route) {
                SettingsScreen(modifier = Modifier.padding(innerPadding))
            }
        }
    }
}

