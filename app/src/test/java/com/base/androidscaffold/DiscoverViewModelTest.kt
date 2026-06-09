package com.base.androidscaffold

import com.base.androidscaffold.data.FeaturedPostRepository
import com.base.androidscaffold.data.NetworkResult
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class DiscoverViewModelTest {
    private class FakeFeaturedPostRepository(
        private val result: NetworkResult<String>,
    ) : FeaturedPostRepository {
        override suspend fun loadFeaturedPostTitle(): NetworkResult<String> = result
    }

    @Test
    fun loadsFeaturedPostIntoUiState() = runTest {
        val viewModel = DiscoverViewModel(
            featuredPostRepository = FakeFeaturedPostRepository(NetworkResult.Success("Remote title")),
            loadDispatcher = UnconfinedTestDispatcher(testScheduler),
        )

        viewModel.loadFeaturedPost()
        advanceUntilIdle()

        assertTrue(viewModel.uiState.value.featuredPostState is NetworkResult.Success<*>)
        assertEquals(
            "Remote title",
            (viewModel.uiState.value.featuredPostState as NetworkResult.Success<*>).value,
        )
    }

    @Test
    fun exposesNetworkErrorInUiState() = runTest {
        val viewModel = DiscoverViewModel(
            featuredPostRepository = FakeFeaturedPostRepository(NetworkResult.Error("Boom")),
            loadDispatcher = UnconfinedTestDispatcher(testScheduler),
        )

        viewModel.loadFeaturedPost()
        advanceUntilIdle()

        assertTrue(viewModel.uiState.value.featuredPostState is NetworkResult.Error)
        assertEquals(
            "Boom",
            (viewModel.uiState.value.featuredPostState as NetworkResult.Error).message,
        )
    }
}

