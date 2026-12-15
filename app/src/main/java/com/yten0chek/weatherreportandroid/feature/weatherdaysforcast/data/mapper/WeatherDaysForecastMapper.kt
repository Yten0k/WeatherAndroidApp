package com.yten0chek.weatherreportandroid.feature.weatherdaysforcast.data.mapper

import com.yten0chek.weatherreportandroid.core.data.remote.dto.HourlyDto
import com.yten0chek.weatherreportandroid.core.data.remote.dto.HourlyWeatherResponseDto
import com.yten0chek.weatherreportandroid.feature.currentweather.data.mapper.weatherEmojiParse
import com.yten0chek.weatherreportandroid.feature.weatherdaysforcast.domain.model.DayForecast
import com.yten0chek.weatherreportandroid.feature.weatherdaysforcast.domain.model.DaysForecast

fun HourlyWeatherResponseDto.toForecastDomain(): DaysForecast {
    return DaysForecast(
        days = List(5) { day ->
            hourly.toDay(
                dayCode = day,
                startHour = day * 24,
            )
        }
    )
}

private fun HourlyDto.toDay(dayCode: Int, startHour: Int): DayForecast {
    return DayForecast(
        dayName = dayCodeParser(dayCode),
        temperatureMax = this.temperature.slice(startHour..(startHour + 24)).max(),
        temperatureMin = this.temperature.slice(startHour..(startHour + 24)).min(),
        weather = weatherEmojiParse(this.weatherCode.slice(startHour..(startHour + 24)).max()),
    )
}

private fun dayCodeParser(code: Int): String = when (code) {
    0 -> "Сегодня"
    1 -> "Завтра"
    2 -> "Послезавтра"
    3 -> "Через 3 дня"
    4 -> "Через 4 дня"
    else -> ""
}