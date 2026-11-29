package com.yten0chek.weatherreportandroid.feature.settings.domain.repository

import com.yten0chek.weatherreportandroid.feature.settings.domain.model.SettingsUnits
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.TemperatureConsts
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.WindSpeedConsts

interface SettingsRepository {
    suspend fun getUnits() : SettingsUnits
    suspend fun putTemperatureUnit(temperatureUnit: TemperatureConsts)
    suspend fun putWindSpeedUnit(windSpeedUnit: WindSpeedConsts)
}