package com.yten0chek.weatherreportandroid.feature.currentweather.di

import com.yten0chek.weatherreportandroid.feature.currentweather.domain.repository.WeatherRepository

interface WeatherExternalDependencies {
    val weatherRepository: WeatherRepository
}