package com.yten0chek.weatherreportandroid.feature.home.data.remote

import com.yten0chek.weatherreportandroid.feature.home.domain.model.Weather

interface RemoteDataSource {
    suspend fun getWeather(latitude: Double, longitude: Double): Weather
}