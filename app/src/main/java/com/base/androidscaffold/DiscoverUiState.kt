package com.base.androidscaffold

import com.base.androidscaffold.data.NetworkResult

data class DiscoverUiState(
    val featuredPostState: NetworkResult<String>? = null,
)

