package com.base.androidscaffold.network

import retrofit2.http.GET

interface JsonPlaceholderService {
    @GET("posts/1")
    suspend fun getFeaturedPost(): RemotePostDto
}

data class RemotePostDto(
    val userId: Int,
    val id: Int,
    val title: String,
    val body: String,
)

