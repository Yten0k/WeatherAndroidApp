package com.yten0chek.weatherreportandroid.feature.weatherdaysforcast.domain.repository

import com.yten0chek.weatherreportandroid.feature.weatherdaysforcast.domain.model.DaysForecast

interface WeatherDaysForecastRepository {
    suspend fun getForecast(latitude: Double, longitude: Double) : DaysForecast
}