package com.yten0chek.weatherreportandroid.feature.cityselection.data.local

import com.yten0chek.weatherreportandroid.feature.cityselection.data.dto.FavoriteCityDto
import com.yten0chek.weatherreportandroid.feature.cityselection.data.dto.ReturnFavorite

interface LocalDataStore {
    suspend fun getDefault() : FavoriteCityDto?
    suspend fun putDefault(id : Long)
    suspend fun addFavorite(
        id : Long,
        name : String,
        latitude : Double,
        longitude : Double
    )

    suspend fun getFavorite() : ReturnFavorite
    suspend fun deleteFavourite(id : Long)
}