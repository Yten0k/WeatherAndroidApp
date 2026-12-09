package com.yten0chek.weatherreportandroid.feature.currentweather.di

import com.yten0chek.weatherreportandroid.feature.currentweather.domain.repository.WeatherRepository
import com.yten0chek.weatherreportandroid.feature.settings.domain.repository.SettingsRepository

interface WeatherExternalDependencies {
    val weatherRepository: WeatherRepository
    val settingsRepository: SettingsRepository
}