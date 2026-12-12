package com.yten0chek.weatherreportandroid.feature.citieslist.data.repository

import com.yten0chek.weatherreportandroid.core.data.local.CitiesLocalDataStore
import com.yten0chek.weatherreportandroid.core.data.local.LocalDataStore
import com.yten0chek.weatherreportandroid.feature.citieslist.data.mapper.toDomain
import com.yten0chek.weatherreportandroid.feature.citieslist.data.remote.GeocodingApi
import com.yten0chek.weatherreportandroid.feature.citieslist.domain.repository.GeocodingRepository
import com.yten0chek.weatherreportandroid.feature.citieslist.domain.model.City
import com.yten0chek.weatherreportandroid.feature.citieslist.domain.model.FavoriteCity
import javax.inject.Inject

class GeocodingRepositoryImpl @Inject constructor(
    private val api : GeocodingApi,
    private val localDataStore: LocalDataStore
) : GeocodingRepository {
    override suspend fun search(input: String): List<City> {
        val response = api.search(input)
        return response.toDomain()
    }

    override suspend fun addFavorite(city: FavoriteCity) {
        localDataStore.addFavorite(
            id = city.id,
            name = city.name,
            latitude = city.latitude,
            longitude = city.longitude,
        )
    }
}