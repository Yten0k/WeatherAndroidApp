package com.yten0chek.weatherreportandroid.feature.currentweather.domain.repository

import com.yten0chek.weatherreportandroid.feature.currentweather.domain.model.DayWeather
import com.yten0chek.weatherreportandroid.feature.currentweather.domain.model.Weather

interface WeatherRepository {
    suspend fun getWeather(latitude: Double, longitude: Double): Weather

    suspend fun getHourlyWeather(latitude: Double, longitude: Double): DayWeather
}