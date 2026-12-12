package com.yten0chek.weatherreportandroid.core.data.local

import android.content.Context
import androidx.datastore.dataStore
import androidx.datastore.preferences.core.doublePreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.yten0chek.weatherreportandroid.core.data.local.dto.FavoriteCityDto
import com.yten0chek.weatherreportandroid.feature.cityselection.data.local.CityDto
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.serialization.json.Json
import javax.inject.Inject

class CitiesLocalDataStore @Inject constructor(
    private val context: Context
) : LocalDataStore {

    private val cityFlow: Flow<CityDto> = context.dataStore.data.map { preferences ->
        CityDto(
            name = preferences[defaultCityName],
            latitude = preferences[defaultCityLatitude],
            longitude = preferences[defaultCityLongitude]
        )
    }

    override suspend fun getDefault(): CityDto {
        return cityFlow.first()
    }

    override suspend fun addFavorite(
        id : Long,
        name: String,
        latitude: Double,
        longitude: Double
    ) {
        val city = FavoriteCityDto(id, name, latitude, longitude)

        context.dataStore.edit { preferences ->
            val cities = preferences[favoriteCitiesKey]
                ?.let { Json.decodeFromString<List<FavoriteCityDto>>(it) }
                .orEmpty()

            if (cities.none { it.id == id }) {
                preferences[favoriteCitiesKey] = Json.encodeToString(cities + city)
            }
        }
    }

    companion object {
        private val Context.dataStore by preferencesDataStore(name = "favorite_cities")
        private val defaultCityName = stringPreferencesKey("city")
        private val defaultCityLatitude = doublePreferencesKey("latitude")
        private val defaultCityLongitude = doublePreferencesKey("longitude")
        private val favoriteCitiesKey = stringPreferencesKey("favorite_cities")
    }
}