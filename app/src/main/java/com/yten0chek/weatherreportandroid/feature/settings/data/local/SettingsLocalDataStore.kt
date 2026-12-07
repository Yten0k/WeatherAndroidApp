package com.yten0chek.weatherreportandroid.feature.settings.data.local

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.yten0chek.weatherreportandroid.feature.settings.data.local.dto.SettingsUnitsDto
import com.yten0chek.weatherreportandroid.feature.settings.di.SettingsScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject


@SettingsScope
class SettingsLocalDataStore @Inject constructor(
    private val context: Context
) : LocalDataStore {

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

    companion object {
        private val Context.dataStore by preferencesDataStore(name = "settings")
        private val temperatureKey = stringPreferencesKey("temperature")
        private val windSpeedKey = stringPreferencesKey("windSpeed")
    }
}
