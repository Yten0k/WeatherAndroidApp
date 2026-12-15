package com.yten0chek.weatherreportandroid.feature.citieslist.data.repository

import com.yten0chek.weatherreportandroid.feature.citieslist.data.mapper.toDomain
import com.yten0chek.weatherreportandroid.feature.citieslist.data.remote.GeocodingApi
import com.yten0chek.weatherreportandroid.feature.citieslist.domain.repository.GeocodingRepository
import com.yten0chek.weatherreportandroid.feature.citieslist.domain.model.City
import com.yten0chek.weatherreportandroid.feature.citieslist.domain.model.FavoriteCityList
import com.yten0chek.weatherreportandroid.feature.cityselection.domain.model.FavoriteCity
import com.yten0chek.weatherreportandroid.feature.cityselection.domain.repository.CitySelectionRepository
import javax.inject.Inject

class GeocodingRepositoryImpl @Inject constructor(
    private val api : GeocodingApi,
    private val cityRepository: CitySelectionRepository,
) : GeocodingRepository {
    override suspend fun search(input: String): List<City> {
        val response = api.search(input)
        return response.toDomain()
    }

    override suspend fun addFavorite(city: FavoriteCityList) {
        cityRepository.addFavorite(
            FavoriteCity(
                id = city.id,
                name = city.name,
                isDefault = false,
                latitude = city.latitude,
                longitude = city.longitude
            )
        )
    }
}