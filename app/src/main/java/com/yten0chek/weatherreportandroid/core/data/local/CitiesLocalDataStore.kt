package com.yten0chek.weatherreportandroid.core.data.local

import android.content.Context
import androidx.datastore.dataStore
import androidx.datastore.preferences.core.MutablePreferences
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
import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.Json
import javax.inject.Inject
import kotlin.collections.orEmpty

class CitiesLocalDataStore @Inject constructor(
    private val context: Context
) : LocalDataStore {

    override suspend fun getDefault(): FavoriteCityDto? {
        var cities = emptyList<FavoriteCityDto>()

        val preferences = context.dataStore.edit { preferences ->
            cities = checkValid(preferences)
        }
        val id = preferences[defaultCityId] ?: return null
        return cities.find { it.id == id }
    }

    override suspend fun putDefault(id: Long) {

        var cityExists = false

        context.dataStore.edit { preferences ->
            val cities = checkValid(preferences)
            cityExists = cities.any { it.id == id }

            if (cityExists) {
                preferences[defaultCityId] = id
            }
        }

        if (!cityExists) {
            throw IllegalStateException("City with id=$id not found")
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
            val cities = checkValid(preferences)

            if (cities.none { it.id == id }) {
                preferences[favoriteCitiesKey] = Json.encodeToString(cities + city)
            }
        }
    }

    override suspend fun getFavorite(): ReturnFavorite {
        var cities = emptyList<FavoriteCityDto>()

        val preferences = context.dataStore.edit { preferences ->
            cities = checkValid(preferences)
        }

        return ReturnFavorite(
            idDefault = preferences[defaultCityId],
            favorites = cities,
        )
    }

    override suspend fun deleteFavourite(id: Long) {
        context.dataStore.edit { preferences ->
            val cities = checkValid(preferences)

            preferences[favoriteCitiesKey] = Json.encodeToString(cities.filterNot { it.id == id })

            if (preferences[defaultCityId] == id)
                preferences.remove(defaultCityId)
        }
    }

    private fun checkValid(preferences : MutablePreferences) : List<FavoriteCityDto>{
        val json = preferences[favoriteCitiesKey] ?: return emptyList()

        return try {
            Json.decodeFromString<List<FavoriteCityDto>>(json)
        } catch (e: SerializationException) {
            preferences.remove(favoriteCitiesKey)
            preferences.remove(defaultCityId)
            emptyList()
        }
    }

    companion object {
        private val Context.dataStore by preferencesDataStore(name = "favorite_cities")
        private val defaultCityId = longPreferencesKey("id")
        private val favoriteCitiesKey = stringPreferencesKey("favorite_cities")
    }
}