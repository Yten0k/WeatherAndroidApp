package com.yten0chek.weatherreportandroid.core.di

import dagger.Module
import dagger.Provides
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Converter
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlin.time.Duration.Companion.seconds

@Module
class NetworkModule {
    @Provides
    fun provideHttpClient() : OkHttpClient {
        return OkHttpClient.Builder()
            .connectTimeout(5.seconds)
            .readTimeout(30.seconds)
            .callTimeout(15.seconds)
            .build()
    }

    @Provides
    fun provideJson(): Json = Json { ignoreUnknownKeys = true }

    @Provides
    fun provideConverterFactory(json: Json) : Converter.Factory{
        return json.asConverterFactory("application/json".toMediaType())

    }
}