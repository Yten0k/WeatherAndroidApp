package com.yten0chek.weatherreportandroid.feature.cityselection.data.local

import android.content.Context
import androidx.datastore.preferences.core.doublePreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class CitySelectLocalDataStore @Inject constructor(
    private val context: Context
) : LocalDataStoreCitySelect {

    private val citySelectFlow: Flow<CityDto> = context.dataStore.data.map { preferences ->
        CityDto(
            name = preferences[defaultCityName],
            latitude = preferences[defaultCityLatitude],
            longitude = preferences[defaultCityLongitude]
        )
    }

    override suspend fun getDefault(): CityDto {
        return citySelectFlow.first()
    }

    companion object {
        private val Context.dataStore by preferencesDataStore(name = "city_select")
        private val defaultCityName = stringPreferencesKey("city")
        private val defaultCityLatitude = doublePreferencesKey("latitude")
        private val defaultCityLongitude = doublePreferencesKey("longitude")
    }
}