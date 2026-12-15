package com.yten0chek.weatherreportandroid.core.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class WeatherResponseDto(
    val current : CurrentDto,
    val daily : DailyDto,
)
