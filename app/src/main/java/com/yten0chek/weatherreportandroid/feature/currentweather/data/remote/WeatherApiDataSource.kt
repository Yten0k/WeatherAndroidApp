package com.yten0chek.weatherreportandroid.feature.currentweather.data.remote

import android.util.Log
import com.yten0chek.weatherreportandroid.feature.currentweather.data.remote.dto.WeatherResponseDto
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import retrofit2.create
import retrofit2.http.GET
import retrofit2.http.Query
import kotlin.time.Duration.Companion.seconds

class WeatherApiDataSource : WeatherRemoteDataSource {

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

    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl("https://api.open-meteo.com/")
        .addConverterFactory(jsonConverterFactory)
        .client(createOkHttpClient())
        .build()



    override suspend fun getWeather(
        latitude: Double,
        longitude: Double
    ): WeatherResponseDto {
        val api = retrofit.create<WeatherApi>()
        Log.d("WeatherApp", "кинул запрос апишке")

        return api.getWeather(latitude, longitude)
    }
}