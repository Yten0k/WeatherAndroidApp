package com.yten0chek.weatherreportandroid.feature.cityselection.data.repository

import com.yten0chek.weatherreportandroid.feature.cityselection.data.local.LocalDataStore
import com.yten0chek.weatherreportandroid.feature.cityselection.data.mapper.toDomain
import com.yten0chek.weatherreportandroid.feature.cityselection.domain.model.FavoriteCity
import com.yten0chek.weatherreportandroid.feature.cityselection.domain.repository.CitySelectionRepository
import javax.inject.Inject

class CitySelectionRepositoryImpl @Inject constructor(
    private val localDataStore: LocalDataStore
) : CitySelectionRepository {
    override suspend fun getDefault(): FavoriteCity? {
        return localDataStore.getDefault()?.toDomain(true)
    }

    override suspend fun putDefault(id: Long) {
        localDataStore.putDefault(id)
    }

    override suspend fun getFavorite(): List<FavoriteCity> {
        val response = localDataStore.getFavorite()
        val id = response.idDefault
        val cities = response.favorites
            .map { city -> city.toDomain(city.id == id) }

        val (defaults, others) = cities.partition { it.isDefault }
        return defaults + others
    }

    override suspend fun deleteFavourite(id: Long) {
        localDataStore.deleteFavourite(id)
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