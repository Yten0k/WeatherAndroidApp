package com.yten0chek.weatherreportandroid.feature.currentweather.data.mapper

import com.yten0chek.weatherreportandroid.feature.currentweather.data.remote.dto.HourlyDto
import com.yten0chek.weatherreportandroid.feature.currentweather.data.remote.dto.HourlyWeatherResponseDto
import com.yten0chek.weatherreportandroid.feature.currentweather.data.remote.dto.WeatherResponseDto
import com.yten0chek.weatherreportandroid.feature.currentweather.domain.model.DayPart
import com.yten0chek.weatherreportandroid.feature.currentweather.domain.model.DayPartWeather
import com.yten0chek.weatherreportandroid.feature.currentweather.domain.model.DayWeather
import com.yten0chek.weatherreportandroid.feature.currentweather.domain.model.Weather
import java.time.LocalDateTime

fun WeatherResponseDto.toDomain(): Weather {
    if (this.daily.temperatureMax.isEmpty() || this.daily.temperatureMin.isEmpty())
        throw IllegalStateException("Empty temperatures lists")

    return Weather(
        temperature = this.current.temperature,
        weather = weatherTextParse(this.current.weatherCode),
        windSpeed = this.current.windSpeed,
        precipitation = this.current.precipitation,
        temperatureMax =
            this.daily.temperatureMax[0],
        temperatureMin =
            this.daily.temperatureMin[0]
    )
}

fun HourlyWeatherResponseDto.toDomain(): DayWeather {
    val hourly = this.hourly
    if (hourly.time.size != hourly.weatherCode.size ||
        hourly.time.size != hourly.temperature.size
    )
        throw IllegalStateException("List size conflict")


    return DayWeather(
        dayWeather = listOf(
            hourly.toPartDay(
                part = DayPart.MORNING,
                leftEdge = 4,
                rightEdge = 12
            ),
            hourly.toPartDay(
                part = DayPart.DAY,
                leftEdge = 12,
                rightEdge = 17,
            ),
            hourly.toPartDay(
                part = DayPart.EVENING,
                leftEdge = 17,
                rightEdge = 23,
            ),
            hourly.toPartDay(
                part = DayPart.NIGHT,
                leftEdge = 24,
                rightEdge = 28,
            )
        )
    )
}

fun HourlyDto.toPartDay(
    part: DayPart,
    leftEdge: Int,
    rightEdge: Int
): DayPartWeather {
    return DayPartWeather(
        time = part,
        temperatureMax = this.temperature.slice(leftEdge..rightEdge).max(),
        temperatureMin = this.temperature.slice(leftEdge..rightEdge).min(),
        weather = weatherEmojiParse(this.weatherCode.slice(leftEdge..rightEdge).max()),
    )
}

fun weatherTextParse(weather: Int): String = when (weather) {
    0 -> "Ясно"
    1 -> "Преимущественно ясно"
    2 -> "Переменная облачность"
    3 -> "Пасмурно"
    45 -> "Туман"
    48 -> "Туман с образованием изморози"
    51 -> "Слабая морось"
    53 -> "Умеренная морось"
    55 -> "Сильная морось"
    56 -> "Слабая переохлаждённая морось"
    57 -> "Сильная переохлаждённая морось"
    61 -> "Слабый дождь"
    63 -> "Умеренный дождь"
    65 -> "Сильный дождь"
    66 -> "Слабый переохлаждённый дождь"
    67 -> "Сильный переохлаждённый дождь"
    71 -> "Слабый снегопад"
    73 -> "Умеренный снегопад"
    75 -> "Сильный снегопад"
    77 -> "Снежные зёрна"
    80 -> "Слабый ливневый дождь"
    81 -> "Умеренный ливневый дождь"
    82 -> "Очень сильный ливневый дождь"
    85 -> "Слабый ливневый снег"
    86 -> "Сильный ливневый снег"
    95 -> "Гроза"
    96 -> "Гроза с небольшим градом"
    97 -> "Сильная гроза"
    99 -> "Гроза с сильным градом"
    else -> "Неизвестно"
}

private fun weatherEmojiParse(weather: Int): String = when (weather) {
    0 -> "☀️"
    1 -> "🌤️"
    2 -> "⛅"
    3 -> "☁️"
    45, 48 -> "🌫️"
    51, 53, 55 -> "🌦️"
    56, 57 -> "🌧️🧊"
    61, 63, 65 -> "🌧️"
    66, 67 -> "🌧️🧊"
    71, 73, 75, 77 -> "🌨️"
    80, 81, 82 -> "🌧️"
    85, 86 -> "🌨️"
    95, 97 -> "⛈️"
    96, 99 -> "⛈️🧊"
    else -> "❓"
}
