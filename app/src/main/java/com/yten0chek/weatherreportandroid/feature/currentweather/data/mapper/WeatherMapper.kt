package com.yten0chek.weatherreportandroid.feature.currentweather.data.mapper

import com.yten0chek.weatherreportandroid.feature.currentweather.data.remote.dto.WeatherResponseDto
import com.yten0chek.weatherreportandroid.feature.currentweather.domain.model.Weather
import javax.inject.Inject

fun WeatherResponseDto.toDomain() : Weather{
    if (this.daily.temperatureMax.isEmpty() || this.daily.temperatureMin.isEmpty())
        throw IllegalStateException("Empty temperatures lists")

    return Weather(
        temperature = this.current.temperature,
        weather = weatherParse(this.current.weatherCode),
        windSpeed = this.current.windSpeed,
        precipitation = this.current.precipitation,
        temperatureMax =
            this.daily.temperatureMax[0],
        temperatureMin =
            this.daily.temperatureMin[0]
    )
}

private fun weatherParse(weather: Int): String {
    when (weather) {
        1 -> return "Солнечно"
        else -> return "Пасмурно"
    }
}
