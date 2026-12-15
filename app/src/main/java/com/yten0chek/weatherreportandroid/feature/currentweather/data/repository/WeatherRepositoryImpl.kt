package com.yten0chek.weatherreportandroid.feature.currentweather.data.repository

import com.yten0chek.weatherreportandroid.feature.currentweather.data.mapper.toDomain
import com.yten0chek.weatherreportandroid.feature.currentweather.data.remote.WeatherApi
import com.yten0chek.weatherreportandroid.feature.currentweather.domain.model.DayWeather
import com.yten0chek.weatherreportandroid.feature.currentweather.domain.model.Weather
import com.yten0chek.weatherreportandroid.feature.currentweather.domain.repository.WeatherRepository
import com.yten0chek.weatherreportandroid.feature.currentweather.data.mapper.toForecastDomain
import com.yten0chek.weatherreportandroid.feature.weatherdaysforcast.domain.model.DaysForecast
import javax.inject.Inject

class WeatherRepositoryImpl @Inject constructor(private val api: WeatherApi) :
    WeatherRepository {
    override suspend fun getWeather(
        latitude: Double,
        longitude: Double,
        isMini: Boolean,
    ): Weather {
        val response = api.getWeather(latitude, longitude)

        return response.toDomain(isMini)
    }

    override suspend fun getHourlyWeather(
        latitude: Double,
        longitude: Double
    ): DayWeather {
        val response = api.getHourlyWeather(latitude, longitude)

        return response.toDomain()
    }

    override suspend fun getForecast(
        latitude: Double,
        longitude: Double
    ): DaysForecast {
        return api.getHourlyWeather(latitude, longitude).toForecastDomain()
    }
}