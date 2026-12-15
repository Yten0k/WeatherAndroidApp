package com.yten0chek.weatherreportandroid.feature.weatherdaysforcast.domain.model

data class DayForecast(
    val dayName : String,
    val temperatureMax : Double,
    val temperatureMin: Double,
    val weather : String,
)

data class DaysForecast(
    val days : List<DayForecast>
)