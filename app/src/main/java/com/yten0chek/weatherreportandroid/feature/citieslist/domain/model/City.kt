package com.yten0chek.weatherreportandroid.feature.citieslist.domain.model

data class City(
    val id: Long,
    val name: String,
    val latitude: Double,
    val longitude: Double,
    val region: String? = null,
    val country: String? = null,
)