package com.yten0chek.weatherreportandroid.feature.citieslist.domain.repository

import com.yten0chek.weatherreportandroid.feature.citieslist.domain.model.City
import com.yten0chek.weatherreportandroid.feature.citieslist.domain.model.FavoriteCityList

interface GeocodingRepository {
    suspend fun search(input : String) : List<City>
    suspend fun addFavorite(city: FavoriteCityList)
}