package com.yten0chek.weatherreportandroid.feature.home.data.repository

import com.yten0chek.weatherreportandroid.feature.home.data.remote.RemoteDataSource
import com.yten0chek.weatherreportandroid.feature.home.domain.model.Weather
import com.yten0chek.weatherreportandroid.feature.home.domain.repository.WeatherRepository

class WeatherRepositoryImpl(val remoteDataSource: RemoteDataSource) :
    WeatherRepository {
    override suspend fun getWeather(
        latitude: Double,
        longitude: Double
    ): Weather {
        return remoteDataSource.getWeather(latitude, longitude)
    }
}