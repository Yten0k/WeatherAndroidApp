package com.yten0chek.weatherreportandroid.feature.currentweather.domain.model

data class Weather(
    val temperature: Double,
    val weather : String,
    val windSpeed : Double,
    val precipitation : Double,
    val temperatureMax : Double,
    val temperatureMin : Double,
)
