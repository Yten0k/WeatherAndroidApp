package com.yten0chek.weatherreportandroid.feature.weatherdaysforcast.ui

import com.yten0chek.weatherreportandroid.feature.currentweather.ui.temperatureParser
import com.yten0chek.weatherreportandroid.core.presentation.toUserMessage
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.TemperatureUnit
import com.yten0chek.weatherreportandroid.feature.weatherdaysforcast.domain.model.DaysForecast

fun WeatherDaysForecastUiState.putCity(city: String): WeatherDaysForecastUiState = copy(city = city)
fun WeatherDaysForecastUiState.startLoading(): WeatherDaysForecastUiState = copy(
    error = null,
    isLoading = true,
)

fun WeatherDaysForecastUiState.putUnit(temperatureUnit: TemperatureUnit): WeatherDaysForecastUiState =
    copy(temperatureUnit = temperatureUnit)

fun WeatherDaysForecastUiState.endLoadingWithData(response: DaysForecast) = copy(
    days = response.days.map { day ->
        UiDayForecast(
            dayName = day.dayName,
            temperatureMax = "${(temperatureUnit.temperatureParser(day.temperatureMax)).toInt()}°",
            temperatureMin = "${(temperatureUnit.temperatureParser(day.temperatureMin)).toInt()}°",
            weather = day.weather
        )
    },
    isLoading = false
)

fun WeatherDaysForecastUiState.endLoadingWithError(error: Throwable) = copy(
    isLoading = false,
    error = error.toUserMessage()
)

fun WeatherDaysForecastUiState.goToSetting(): WeatherDaysForecastUiState =
    copy(effect = WeatherDaysForecastUiEffect.OnSettings)

fun WeatherDaysForecastUiState.goToBack(): WeatherDaysForecastUiState =
    copy(effect = WeatherDaysForecastUiEffect.OnBack)

fun WeatherDaysForecastUiState.effectHandled(): WeatherDaysForecastUiState = copy(effect = null)