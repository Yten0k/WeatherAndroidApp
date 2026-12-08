package com.yten0chek.weatherreportandroid.feature.currentweather.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class HourlyWeatherResponseDto(
    val hourly: HourlyDto,
)