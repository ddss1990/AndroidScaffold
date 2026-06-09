package com.base.androidscaffold.data

import com.base.androidscaffold.network.JsonPlaceholderService
import java.io.IOException

class RemotePostRepository(
    private val service: JsonPlaceholderService,
) : FeaturedPostRepository {
    override suspend fun loadFeaturedPostTitle(): NetworkResult<String> {
        return try {
            NetworkResult.Success(service.getFeaturedPost().title)
        } catch (error: IOException) {
            NetworkResult.Error(message = "Network error", throwable = error)
        } catch (error: Exception) {
            NetworkResult.Error(message = error.message ?: "Unknown error", throwable = error)
        }
    }
}

