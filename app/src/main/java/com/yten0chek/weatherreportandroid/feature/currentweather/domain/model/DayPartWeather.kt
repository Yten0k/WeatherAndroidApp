package com.yten0chek.weatherreportandroid.feature.currentweather.domain.model

import java.time.LocalDateTime

data class DayPartWeather(
    val time: DayPart,
    val temperatureMax: Double,
    val temperatureMin: Double,
    val weather: String,
)