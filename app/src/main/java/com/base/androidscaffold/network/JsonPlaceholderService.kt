package com.base.androidscaffold.network

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass
import retrofit2.http.GET

interface JsonPlaceholderService {
    @GET("posts/1")
    suspend fun getFeaturedPost(): RemotePostDto
}

@JsonClass(generateAdapter = true)
data class RemotePostDto(
    @param:Json(name = "userId")
    val authorId: Int,
    val id: Int,
    val title: String,
    val body: String,
    @param:Json(name = "is_featured")
    val isFeatured: Boolean = false,
    @param:Json(name = "tag_list")
    val tags: List<String> = emptyList(),
    val metadata: RemotePostMetadata = RemotePostMetadata(),
    @Transient
    val localCacheHint: String = "",
)

@JsonClass(generateAdapter = true)
data class RemotePostMetadata(
    @param:Json(name = "source_name")
    val sourceName: String = "jsonplaceholder",
    @param:Json(name = "priority_level")
    val priorityLevel: Int = 0,
)

