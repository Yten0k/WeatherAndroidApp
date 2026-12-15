package com.yten0chek.weatherreportandroid.feature.cityselection.domain.repository

import com.yten0chek.weatherreportandroid.feature.citieslist.domain.model.City
import com.yten0chek.weatherreportandroid.feature.cityselection.domain.model.FavoriteCity

interface CitySelectionRepository {
    suspend fun getDefault() : FavoriteCity?
    suspend fun putDefault(id : Long)
    suspend fun getFavorite() : List<FavoriteCity>
    suspend fun deleteFavourite(id : Long)
    suspend fun addFavorite(city: FavoriteCity)
}