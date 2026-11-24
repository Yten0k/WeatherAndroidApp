package com.yten0chek.weatherreportandroid.feature.home.domain.model

data class Weather(
    val temperature_2m: Double,
    val wind_speed_10m: Double,
    val precipitation: Double,
    val weather_code: Int,
    val temperature_2m_min: Double,
    val temperature_2m_max: Double,
)
