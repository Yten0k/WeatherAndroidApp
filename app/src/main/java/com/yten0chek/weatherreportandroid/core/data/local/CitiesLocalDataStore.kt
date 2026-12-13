package com.yten0chek.weatherreportandroid.core.data.local

import android.content.Context
import androidx.datastore.dataStore
import androidx.datastore.preferences.core.doublePreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.yten0chek.weatherreportandroid.core.data.local.dto.FavoriteCityDto
import com.yten0chek.weatherreportandroid.core.data.local.dto.ReturnFavorite
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.serialization.json.Json
import javax.inject.Inject
import kotlin.collections.orEmpty

class CitiesLocalDataStore @Inject constructor(
    private val context: Context
) : LocalDataStore {

    override suspend fun getDefault(): FavoriteCityDto? {
        val preferences = context.dataStore.data.first()
        val id = preferences[defaultCityId] ?: return null

        val cities = preferences[favoriteCitiesKey]
            ?.let { Json.decodeFromString<List<FavoriteCityDto>>(it) }
            .orEmpty()

        return cities.find { it.id == id }
    }

    override suspend fun putDefault(id: Long) {

        context.dataStore.edit { preferences ->
            val cities = preferences[favoriteCitiesKey]
                ?.let { Json.decodeFromString<List<FavoriteCityDto>>(it) }
                .orEmpty()
            if (cities.find { it.id == id } != null)
                preferences[defaultCityId] = id
        }

    }

    override suspend fun addFavorite(
        id: Long,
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

    override suspend fun getFavorite(): ReturnFavorite {
        val preferences = context.dataStore.data.first()

        return ReturnFavorite(
            idDefault = preferences[defaultCityId],
            favorites = preferences[favoriteCitiesKey]
                ?.let { Json.decodeFromString<List<FavoriteCityDto>>(it) }
                .orEmpty()
        )
    }

    override suspend fun deleteFavourite(id: Long) {
        context.dataStore.edit { preferences ->
            val cities = preferences[favoriteCitiesKey]
                ?.let { Json.decodeFromString<List<FavoriteCityDto>>(it) }
                .orEmpty()

            preferences[favoriteCitiesKey] = Json.encodeToString(cities.filterNot { it.id == id })

            if (preferences[defaultCityId] == id)
                preferences.remove(defaultCityId)
        }
    }

    companion object {
        private val Context.dataStore by preferencesDataStore(name = "favorite_cities")
        private val defaultCityId = longPreferencesKey("id")
        private val favoriteCitiesKey = stringPreferencesKey("favorite_cities")
    }
}