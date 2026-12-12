package com.yten0chek.weatherreportandroid.core.data.local

import com.yten0chek.weatherreportandroid.feature.cityselection.data.local.CityDto

interface LocalDataStore {
    suspend fun getDefault() : CityDto
    suspend fun addFavorite(
        id : Long,
        name : String,
        latitude : Double,
        longitude : Double
    )
}