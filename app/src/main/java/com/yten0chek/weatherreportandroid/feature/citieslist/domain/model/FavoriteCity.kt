package com.yten0chek.weatherreportandroid.feature.citieslist.domain.model

data class FavoriteCity(
    val id : Long,
    val name : String,
    val displayName : String,
    val latitude : Double,
    val longitude : Double,
)