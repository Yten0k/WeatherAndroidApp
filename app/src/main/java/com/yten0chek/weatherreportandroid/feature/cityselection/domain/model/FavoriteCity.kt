package com.yten0chek.weatherreportandroid.feature.cityselection.domain.model

data class FavoriteCity(
    val id : Long,
    val name : String,
    val isDefault : Boolean,
    val latitude: Double,
    val longitude: Double,
)
