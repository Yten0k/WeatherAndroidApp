package com.yten0chek.weatherreportandroid.feature.citieslist.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class GeocodingResponseDto(
    val results: List<GeocodingPlaceDto>? = null,
)