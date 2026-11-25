package com.yten0chek.weatherreportandroid.feature.currentweather.data.remote

import com.yten0chek.weatherreportandroid.feature.currentweather.data.remote.dto.CurrentDto
import com.yten0chek.weatherreportandroid.feature.currentweather.data.remote.dto.DailyDto
import com.yten0chek.weatherreportandroid.feature.currentweather.data.remote.dto.WeatherResponseDto
import kotlinx.coroutines.delay
import kotlin.random.Random
import kotlin.time.Duration.Companion.seconds

class FakeWeatherRemoteDataSource : WeatherRemoteDataSource {
    override suspend fun getWeather(
        latitude: Double,
        longitude: Double
    ): WeatherResponseDto {
        delay(3.seconds)
        if(Random.nextInt(10) < 3)
            throw Exception()
        return WeatherResponseDto(
            current = CurrentDto(
                temperature = 3.3,
                windSpeed = 1.5,
                precipitation = 2.2,
                weatherCode = 1
            ),
            daily = DailyDto(
                temperatureMax = listOf(5.6, 4.2),
                temperatureMin = listOf(1.0, -2.4),
                time = listOf("2026-01-01", "2026-01-02")
            )
        )
    }
}