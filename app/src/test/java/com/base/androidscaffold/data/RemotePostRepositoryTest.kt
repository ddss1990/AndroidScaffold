package com.base.androidscaffold.data

import com.base.androidscaffold.network.JsonPlaceholderService
import com.squareup.moshi.Moshi
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

class RemotePostRepositoryTest {
    @Test
    fun loadsRemotePostTitleWithRetrofitMoshiCodegenAndSuspendApi() {
        val server = MockWebServer()
        server.enqueue(
            MockResponse().setBody(
                """
                {
                  "userId": 1,
                  "id": 1,
                  "title": "Network scaffold title",
                  "body": "retrofit body"
                }
                """.trimIndent(),
            ),
        )
        server.start()

        try {
            val moshi = Moshi.Builder().build()
            val retrofit = Retrofit.Builder()
                .baseUrl(server.url("/"))
                .addConverterFactory(MoshiConverterFactory.create(moshi))
                .build()
            val service = retrofit.create(JsonPlaceholderService::class.java)
            val repository = RemotePostRepository(service)

            val result = runBlocking {
                repository.loadFeaturedPostTitle()
            }

            assertTrue(result is NetworkResult.Success<*>)
            assertEquals(
                "Network scaffold title",
                (result as NetworkResult.Success<*>).value,
            )
            assertEquals("/posts/1", server.takeRequest().path)
        } finally {
            server.shutdown()
        }
    }
}

