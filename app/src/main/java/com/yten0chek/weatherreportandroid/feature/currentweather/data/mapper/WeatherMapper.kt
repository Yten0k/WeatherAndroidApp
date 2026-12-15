package com.yten0chek.weatherreportandroid.feature.currentweather.data.mapper

import com.yten0chek.weatherreportandroid.core.data.remote.dto.HourlyDto
import com.yten0chek.weatherreportandroid.core.data.remote.dto.HourlyWeatherResponseDto
import com.yten0chek.weatherreportandroid.core.data.remote.dto.WeatherResponseDto
import com.yten0chek.weatherreportandroid.core.presentation.parsers.weatherEmojiParse
import com.yten0chek.weatherreportandroid.core.presentation.parsers.weatherTextParse
import com.yten0chek.weatherreportandroid.feature.currentweather.domain.model.DayPart
import com.yten0chek.weatherreportandroid.feature.currentweather.domain.model.DayPartWeather
import com.yten0chek.weatherreportandroid.feature.currentweather.domain.model.DayWeather
import com.yten0chek.weatherreportandroid.feature.currentweather.domain.model.Weather

fun WeatherResponseDto.toDomain(isMini: Boolean): Weather {
    if (this.daily.temperatureMax.isEmpty() || this.daily.temperatureMin.isEmpty())
        throw IllegalStateException("Empty temperatures lists")

    return Weather(
        temperature = current.temperature,
        weather = if (isMini) weatherEmojiParse(current.weatherCode) else weatherTextParse(current.weatherCode),
        windSpeed = current.windSpeed,
        precipitation = current.precipitation,
        temperatureMax = daily.temperatureMax[0],
        temperatureMin = daily.temperatureMin[0]
    )
}

fun HourlyWeatherResponseDto.toDomain(): DayWeather {

    return DayWeather(
        dayWeather = listOf(
            hourly.toPartDay(
                part = DayPart.MORNING,
                startHour = 4,
                endHour = 12
            ),
            hourly.toPartDay(
                part = DayPart.DAY,
                startHour = 12,
                endHour = 17,
            ),
            hourly.toPartDay(
                part = DayPart.EVENING,
                startHour = 17,
                endHour = 23,
            ),
            hourly.toPartDay(
                part = DayPart.NIGHT,
                startHour = 24,
                endHour = 28,
            )
        )
    )
}

private fun HourlyDto.toPartDay(
    part: DayPart,
    startHour: Int,
    endHour: Int
): DayPartWeather {
    return DayPartWeather(
        time = part,
        temperatureMax = this.temperature.slice(startHour..endHour).max(),
        temperatureMin = this.temperature.slice(startHour..endHour).min(),
        weather = weatherEmojiParse(this.weatherCode.slice(startHour..endHour).max()),
    )
}
