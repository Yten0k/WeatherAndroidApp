package com.yten0chek.weatherreportandroid.feature.currentweather.domain.repository

import com.yten0chek.weatherreportandroid.feature.currentweather.domain.model.DayWeather
import com.yten0chek.weatherreportandroid.feature.currentweather.domain.model.Weather
import com.yten0chek.weatherreportandroid.feature.weatherdaysforcast.domain.model.DaysForecast

interface WeatherRepository {
    suspend fun getWeather(latitude: Double, longitude: Double, isMini : Boolean = false): Weather

    suspend fun getHourlyWeather(latitude: Double, longitude: Double): DayWeather

    suspend fun getForecast(latitude: Double, longitude: Double) : DaysForecast
}