package com.yten0chek.weatherreportandroid.feature.currentweather.ui

import com.yten0chek.weatherreportandroid.feature.currentweather.domain.model.DayPartWeather

fun HomeUiState.putCity(city: String): HomeUiState = copy(city = city)

fun HomeUiState.startLoading(): HomeUiState =
    copy(isLoading = true, error = null, dayPartsWeather = null)

fun HomeUiState.endLoadingWithError(error: Throwable): HomeUiState =
    copy(
        isLoading = false,
        error = error.toString(),
        temperature = "—",
        windSpeed = "Ветер: —",
        weatherSummary = "Нет данных",
        dayPartsWeather = null
    )

fun HomeUiState.endLoadingWithData(
    temperature: Double,
    windSpeed: Double,
    temperatureMax: Double,
    temperatureMin: Double,
    weather: String,
    precipitation: Double,
    dayPartsWeather: List<DayPartWeather>,
    ): HomeUiState =
    copy(
        isLoading = false,
        temperature = "${temperature.toInt()}°",
        weatherSummary =
            "$weather ${temperatureMax.toInt()}°/${temperatureMin.toInt()}°",
        windSpeed = "Ветер: $windSpeed м/с",
        precipitation = "Уровень осадков: $precipitation мм",
        dayPartsWeather = dayPartsWeather.map { part ->
            PartsWeather(
                time = part.time,
                temperatureMax = "${part.temperatureMax.toInt()}°",
                temperatureMin = "${part.temperatureMin.toInt()}°",
                weather = part.weather,
            )
        }
    )

fun HomeUiState.goToSettings(): HomeUiState = copy(effect = HomeUiEffect.OnSettings)

fun HomeUiState.goToCitySelect(): HomeUiState = copy(effect = HomeUiEffect.OnCitySelect)

fun HomeUiState.effectHandled(): HomeUiState = copy(effect = null)

