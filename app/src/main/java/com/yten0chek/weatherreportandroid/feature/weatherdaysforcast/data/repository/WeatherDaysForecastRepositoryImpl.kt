package com.yten0chek.weatherreportandroid.feature.weatherdaysforcast.data.repository

import com.yten0chek.weatherreportandroid.core.data.remote.WeatherApi
import com.yten0chek.weatherreportandroid.feature.weatherdaysforcast.data.mapper.toForecastDomain
import com.yten0chek.weatherreportandroid.feature.weatherdaysforcast.domain.model.DaysForecast
import com.yten0chek.weatherreportandroid.feature.weatherdaysforcast.domain.repository.WeatherDaysForecastRepository
import javax.inject.Inject

class WeatherDaysForecastRepositoryImpl @Inject constructor(
    private val api : WeatherApi
) : WeatherDaysForecastRepository {
    override suspend fun getForecast(latitude: Double, longitude: Double): DaysForecast {
        return api.getHourlyWeather(latitude, longitude).toForecastDomain()
    }
}

