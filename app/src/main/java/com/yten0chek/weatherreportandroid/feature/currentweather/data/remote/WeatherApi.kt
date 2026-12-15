package com.yten0chek.weatherreportandroid.feature.currentweather.data.remote

import com.yten0chek.weatherreportandroid.feature.currentweather.data.remote.dto.HourlyWeatherResponseDto
import com.yten0chek.weatherreportandroid.feature.currentweather.data.remote.dto.WeatherResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApi {
    @GET(
        "v1/forecast" +
                "?current=temperature_2m,wind_speed_10m,precipitation,weather_code" +
                "&daily=temperature_2m_max,temperature_2m_min&timezone=auto"
    )
    suspend fun getWeather(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double
    ): WeatherResponseDto

    @GET(
        "v1/forecast" +
                "?hourly=temperature_2m,weather_code,wind_speed_10m" +
                "&timezone=auto"
    )
    suspend fun getHourlyWeather(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double,
    ): HourlyWeatherResponseDto
}