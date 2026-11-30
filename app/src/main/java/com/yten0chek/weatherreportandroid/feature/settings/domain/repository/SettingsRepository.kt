package com.yten0chek.weatherreportandroid.feature.settings.domain.repository

import com.yten0chek.weatherreportandroid.feature.settings.domain.model.SettingsUnits
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.TemperatureUnit
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.WindSpeedUnit

interface SettingsRepository {
    suspend fun getUnits() : SettingsUnits
    suspend fun putTemperatureUnit(temperatureUnit: TemperatureUnit)
    suspend fun putWindSpeedUnit(windSpeedUnit: WindSpeedUnit)
}