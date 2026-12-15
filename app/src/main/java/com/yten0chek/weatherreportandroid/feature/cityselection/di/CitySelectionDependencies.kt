package com.yten0chek.weatherreportandroid.feature.cityselection.di

import android.content.Context
import com.yten0chek.weatherreportandroid.core.data.local.LocalDataStore
import com.yten0chek.weatherreportandroid.feature.cityselection.domain.repository.CitySelectionRepository
import com.yten0chek.weatherreportandroid.feature.currentweather.domain.repository.WeatherRepository
import com.yten0chek.weatherreportandroid.feature.settings.domain.repository.SettingsRepository

interface CitySelectionDependencies {
    val localDataStore: LocalDataStore
    val weatherRepository : WeatherRepository
    val settingsRepository : SettingsRepository
}