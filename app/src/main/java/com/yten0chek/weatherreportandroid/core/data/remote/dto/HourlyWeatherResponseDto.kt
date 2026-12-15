package com.yten0chek.weatherreportandroid.core.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class HourlyWeatherResponseDto(
    val hourly: HourlyDto,
)