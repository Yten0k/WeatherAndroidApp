package com.yten0chek.weatherreportandroid.feature.settings.data.local

import android.content.Context
import androidx.datastore.dataStore
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.yten0chek.weatherreportandroid.feature.settings.data.local.dto.SettingsUnitsDto
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.SettingsUnits
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.TemperatureConsts
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.WindSpeedConsts
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "settings")

class SettingsLocalDataStore(private val context: Context) : LocalDataStore {
    private val temperatureKey = stringPreferencesKey("temperature")
    private val windSpeedKey = stringPreferencesKey("windSpeed")

    val settingsFlow: Flow<SettingsUnitsDto> = context.dataStore.data.map { preferences ->
        SettingsUnitsDto(
            temperature = preferences[temperatureKey],
            windSpeed = preferences[windSpeedKey]
        )
    }

    override suspend fun putTemperature(temperature: String) {
        context.dataStore.edit { preferences ->
            preferences[temperatureKey] = temperature
        }
    }

    override suspend fun putWindSpeed(windSpeed: String) {
        context.dataStore.edit { preferences ->
            preferences[windSpeedKey] = windSpeed
        }
    }

    override suspend fun getUnits(): SettingsUnitsDto {
        return SettingsUnitsDto(
            temperature = settingsFlow.first().temperature,
            windSpeed = settingsFlow.first().windSpeed,
        )
    }
}
