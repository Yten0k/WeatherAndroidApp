package com.yten0chek.weatherreportandroid.feature.cityselection.data.local

interface LocalDataStoreCitySelect {
    suspend fun getDefault() : CityDto
}