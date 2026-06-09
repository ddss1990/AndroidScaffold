package com.base.androidscaffold.data

interface FeaturedPostRepository {
    suspend fun loadFeaturedPostTitle(): NetworkResult<String>
}

