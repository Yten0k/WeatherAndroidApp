package com.yten0chek.weatherreportandroid.feature.currentweather.data.remote

import com.yten0chek.weatherreportandroid.feature.currentweather.data.remote.dto.WeatherResponseDto

interface WeatherRemoteDataSource {
    suspend fun getWeather(latitude: Double, longitude: Double): WeatherResponseDto
}