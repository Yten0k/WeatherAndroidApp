package com.yten0chek.weatherreportandroid.feature.currentweather.data.repository

import android.util.Log
import androidx.compose.ui.res.stringResource
import com.yten0chek.weatherreportandroid.R
import com.yten0chek.weatherreportandroid.feature.currentweather.data.remote.WeatherRemoteDataSource
import com.yten0chek.weatherreportandroid.feature.currentweather.domain.model.Weather
import com.yten0chek.weatherreportandroid.feature.currentweather.domain.repository.WeatherRepository

class WeatherRepositoryImpl(val remoteDataSource: WeatherRemoteDataSource) :
    WeatherRepository {
    override suspend fun getWeather(
        latitude: Double,
        longitude: Double
    ): Weather {
        Log.d("WeatherApp", "начинаю формирование запроса")
        val response = remoteDataSource.getWeather(latitude, longitude)

        if (response.daily.temperatureMax.isEmpty() || response.daily.temperatureMin.isEmpty())
            throw IllegalStateException("Empty temperatures lists")

        val weather = Weather(
            temperature = response.current.temperature,
            weather = weatherParse(response.current.weatherCode),
            windSpeed = response.current.windSpeed,
            precipitation = response.current.precipitation,
            temperatureMax =
                response.daily.temperatureMax[0],
            temperatureMin =
                response.daily.temperatureMin[0]
        )
        Log.d("WeatherApp", "получил и обработал запрос")

        return weather
    }

    private fun weatherParse(weather: Int): String {
        when (weather) {
            1 -> return "Солнечно"
            else -> return "Пасмурно"
        }
    }
}