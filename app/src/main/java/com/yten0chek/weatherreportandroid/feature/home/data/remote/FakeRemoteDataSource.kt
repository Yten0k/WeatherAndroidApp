package com.yten0chek.weatherreportandroid.feature.home.data.remote

import com.yten0chek.weatherreportandroid.feature.home.domain.model.Weather
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.seconds

class FakeRemoteDataSource : RemoteDataSource {
    override suspend fun getWeather(
        latitude: Double,
        longitude: Double
    ): Weather {
        delay(3.seconds)
        return Weather(
            temperature_2m = 1.1,
            wind_speed_10m = 3.5,
            precipitation = 2.3,
            weather_code = 1,
            temperature_2m_min = 0.0,
            temperature_2m_max = 2.1
        )
    }
}