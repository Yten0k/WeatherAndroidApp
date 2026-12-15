package com.yten0chek.weatherreportandroid.core.data.local.dto

import kotlinx.serialization.Serializable

@Serializable
data class FavoriteCityDto(
    val id: Long,
    val name: String,
    val latitude: Double,
    val longitude: Double,
)

data class ReturnFavorite(
    val idDefault : Long?,
    val favorites : List<FavoriteCityDto>
)