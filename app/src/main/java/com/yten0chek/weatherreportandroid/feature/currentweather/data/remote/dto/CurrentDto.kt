package com.yten0chek.weatherreportandroid.feature.currentweather.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CurrentDto (
    @SerialName("temperature_2m") val temperature: Double,
    @SerialName("wind_speed_10m")val windSpeed : Double,
    val precipitation : Double,
    @SerialName("weather_code")val weatherCode : Int,
)