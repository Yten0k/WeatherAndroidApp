package com.yten0chek.weatherreportandroid.feature.weatherdaysforcast.di

import com.yten0chek.weatherreportandroid.feature.currentweather.domain.repository.WeatherRepository
import com.yten0chek.weatherreportandroid.feature.settings.domain.repository.SettingsRepository
import com.yten0chek.weatherreportandroid.feature.weatherdaysforcast.domain.repository.WeatherDaysForecastRepository

interface WeatherDaysForecastDependencies {
    val weatherDaysForecastRepository: WeatherDaysForecastRepository
    val settingsRepository: SettingsRepository
    val weatherRepository: WeatherRepository
}