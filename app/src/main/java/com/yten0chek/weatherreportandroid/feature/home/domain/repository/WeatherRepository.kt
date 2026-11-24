package com.yten0chek.weatherreportandroid.feature.home.domain.repository

import com.yten0chek.weatherreportandroid.feature.home.domain.model.Weather

interface WeatherRepository {
    suspend fun getWeather(latitude: Double, longitude: Double): Weather
}