package com.yten0chek.weatherreportandroid.core.data.local.dto

import kotlinx.serialization.Serializable

@Serializable
data class FavoriteCityDto(
    val id: Long,
    val name: String,
    val latitude: Double,
    val longitude: Double,
)
