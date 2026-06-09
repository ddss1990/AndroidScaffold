package com.base.androidscaffold.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.base.androidscaffold.AppLevelViewModel
import com.base.androidscaffold.MainViewModel
import com.base.androidscaffold.R
import com.base.androidscaffold.navigation.AppDestination

const val HOME_MAIN_STATUS_TAG = "home_main_status"
const val HOME_APP_STATUS_TAG = "home_app_status"

@Composable
fun HomeScreen(
    mainViewModel: MainViewModel,
    appLevelViewModel: AppLevelViewModel,
    modifier: Modifier = Modifier,
) {
    val state by mainViewModel.uiState.collectAsStateWithLifecycle()
    val appState by appLevelViewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp)
            .testTag(AppDestination.Home.screenTag),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text(
            text = stringResource(R.string.home_title),
            style = MaterialTheme.typography.headlineMedium,
        )
        Text(
            modifier = Modifier.testTag(HOME_MAIN_STATUS_TAG),
            text = stringResource(
                R.string.main_status,
                state.title,
                state.counter,
                state.loaded,
            ),
            style = MaterialTheme.typography.bodyLarge,
        )
        Text(
            modifier = Modifier.testTag(HOME_APP_STATUS_TAG),
            text = stringResource(
                R.string.app_level_status,
                appState.applicationType,
                appState.eventCount,
            ),
            style = MaterialTheme.typography.bodyLarge,
        )
        Button(onClick = mainViewModel::increment) {
            Text(text = stringResource(R.string.increment))
        }
        Button(onClick = appLevelViewModel::trackEvent) {
            Text(text = stringResource(R.string.track_app_event))
        }
    }
}

