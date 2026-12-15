package com.yten0chek.weatherreportandroid.feature.cityselection.di

import com.yten0chek.weatherreportandroid.feature.cityselection.data.local.LocalDataStore
import com.yten0chek.weatherreportandroid.feature.currentweather.domain.repository.WeatherRepository
import com.yten0chek.weatherreportandroid.feature.settings.domain.repository.SettingsRepository

interface CitySelectionDependencies {
    val localDataStore: LocalDataStore
    val weatherRepository : WeatherRepository
    val settingsRepository : SettingsRepository
}