package com.base.androidscaffold.network

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import com.squareup.moshi.Moshi
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

private const val BASE_URL = "https://jsonplaceholder.typicode.com/"

fun createOkHttpClient(): OkHttpClient {
    val logger = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BASIC
    }

    return OkHttpClient.Builder()
        .addInterceptor(logger)
        .build()
}

fun createJsonPlaceholderService(
    okHttpClient: OkHttpClient = createOkHttpClient(),
): JsonPlaceholderService {
    val moshi = Moshi.Builder().build()

    return Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(MoshiConverterFactory.create(moshi))
        .build()
        .create(JsonPlaceholderService::class.java)
}

