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
import com.base.androidscaffold.DiscoverViewModel
import com.base.androidscaffold.R
import com.base.androidscaffold.data.NetworkResult
import com.base.androidscaffold.navigation.AppDestination

@Composable
fun DiscoverScreen(
    discoverViewModel: DiscoverViewModel,
    modifier: Modifier = Modifier,
) {
    val state by discoverViewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp)
            .testTag(AppDestination.Discover.screenTag),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            text = stringResource(R.string.discover_title),
            style = MaterialTheme.typography.headlineMedium,
        )
        Text(text = stringResource(R.string.discover_body))
        Text(
            text = when (val remoteState = state.featuredPostState) {
                null -> stringResource(R.string.featured_post_idle)
                NetworkResult.Loading -> stringResource(R.string.featured_post_loading)
                is NetworkResult.Success -> stringResource(R.string.featured_post_loaded, remoteState.value)
                is NetworkResult.Error -> stringResource(R.string.featured_post_error, remoteState.message)
            },
            style = MaterialTheme.typography.bodyLarge,
        )
        Button(onClick = discoverViewModel::loadFeaturedPost) {
            Text(text = stringResource(R.string.load_featured_post))
        }
    }
}

