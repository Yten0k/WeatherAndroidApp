package com.yten0chek.weatherreportandroid.feature.settings.data.repository

import com.yten0chek.weatherreportandroid.feature.settings.data.local.LocalDataStore
import com.yten0chek.weatherreportandroid.feature.settings.data.mapper.fromTConstToString
import com.yten0chek.weatherreportandroid.feature.settings.data.mapper.fromWSConstToString
import com.yten0chek.weatherreportandroid.feature.settings.data.mapper.toDomain
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.SettingsUnits
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.TemperatureConsts
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.WindSpeedConsts
import com.yten0chek.weatherreportandroid.feature.settings.domain.repository.SettingsRepository

class SettingsRepositoryImpl(private val localDataStore: LocalDataStore) : SettingsRepository {
    override suspend fun getUnits(): SettingsUnits {
        return localDataStore.getUnits().toDomain()
    }

    override suspend fun putTemperatureUnit(temperatureUnit: TemperatureConsts) {
        localDataStore.putTemperature(temperatureUnit.fromTConstToString())
    }

    override suspend fun putWindSpeedUnit(windSpeedUnit: WindSpeedConsts) {
        localDataStore.putWindSpeed(windSpeedUnit.fromWSConstToString())
    }

}