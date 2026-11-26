package com.yten0chek.weatherreportandroid.feature.currentweather.data.remote

import com.yten0chek.weatherreportandroid.feature.currentweather.data.remote.dto.WeatherResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherRemoteDataSource {

    suspend fun getWeather(latitude: Double, longitude: Double): WeatherResponseDto
}