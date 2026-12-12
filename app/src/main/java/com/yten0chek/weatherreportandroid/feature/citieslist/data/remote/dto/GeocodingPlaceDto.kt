package com.yten0chek.weatherreportandroid.feature.citieslist.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GeocodingPlaceDto(
    val id: Long,
    val name: String,
    val latitude: Double,
    val longitude: Double,
    @SerialName("admin1") val region: String? = null,
    val country: String? = null,
)
