package com.yten0chek.weatherreportandroid.feature.settings.data.local

import com.yten0chek.weatherreportandroid.feature.settings.data.local.dto.SettingsUnitsDto


interface LocalDataStoreSettings {
    suspend fun putTemperature(temperature: String)
    suspend fun putWindSpeed(windSpeed: String)

    suspend fun getUnits() : SettingsUnitsDto
}