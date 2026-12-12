package com.yten0chek.weatherreportandroid.feature.settings.data.repository

import com.yten0chek.weatherreportandroid.feature.settings.data.local.LocalDataStoreSettings
import com.yten0chek.weatherreportandroid.feature.settings.data.mapper.fromTConstToString
import com.yten0chek.weatherreportandroid.feature.settings.data.mapper.fromWSConstToString
import com.yten0chek.weatherreportandroid.feature.settings.data.mapper.toDomain
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.SettingsUnits
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.TemperatureUnit
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.WindSpeedUnit
import com.yten0chek.weatherreportandroid.feature.settings.domain.repository.SettingsRepository
import javax.inject.Inject

class SettingsRepositoryImpl @Inject constructor(
    private val localDataStore: LocalDataStoreSettings
) : SettingsRepository {
    override suspend fun getUnits(): SettingsUnits {
        return localDataStore.getUnits().toDomain()
    }

    override suspend fun putTemperatureUnit(temperatureUnit: TemperatureUnit) {
        localDataStore.putTemperature(temperatureUnit.fromTConstToString())
    }

    override suspend fun putWindSpeedUnit(windSpeedUnit: WindSpeedUnit) {
        localDataStore.putWindSpeed(windSpeedUnit.fromWSConstToString())
    }

}