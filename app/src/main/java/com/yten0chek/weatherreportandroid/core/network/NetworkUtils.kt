package com.yten0chek.weatherreportandroid.core.network

import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlin.time.Duration.Companion.seconds

private val json = Json {
    ignoreUnknownKeys = true
}
private val jsonConverterFactory =
    json.asConverterFactory("application/json".toMediaType())

private fun createOkHttpClient() : OkHttpClient =
    OkHttpClient.Builder()
        .connectTimeout(5.seconds)
        .readTimeout(30.seconds)
        .callTimeout(15.seconds)
        .build()

val retrofit: Retrofit = Retrofit.Builder()
    .baseUrl("https://api.open-meteo.com/")
    .addConverterFactory(jsonConverterFactory)
    .client(createOkHttpClient())
    .build()