package com.yten0chek.weatherreportandroid.feature.currentweather.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class DailyDto(
    @SerialName("temperature_2m_max") val temperatureMax : List<Double>,
    @SerialName("temperature_2m_min") val temperatureMin : List<Double>,
    val time: List<String>
)
