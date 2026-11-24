package com.yten0chek.weatherreportandroid.core.city.domain.model

data class CityDto(
    val id: Int,
    val name : String,
    val latitude: Double,
    val longitude: Double,
    val country : String? = null,
    val admin1: String? = null
)