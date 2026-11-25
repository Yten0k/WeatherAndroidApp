package com.yten0chek.weatherreportandroid.feature.currentweather.ui

fun HomeUiState.startLoading() : HomeUiState =
    copy(isLoading = true, error = null)

fun HomeUiState.endLoadingWithError(error: Throwable) : HomeUiState =
    copy(
        isLoading = false,
        error = error.toString(),
        temperature = "—",
        windSpeed = "Ветер: —",
        weatherSummary = "Нет данных",
    )

fun HomeUiState.endLoadingWithData(
    temperature : Int,
    windSpeed : Double,
    temperatureMax : Int,
    temperatureMin: Int,
    weather : String) : HomeUiState =
    copy(
        isLoading = false,
        temperature = "$temperature°",
        weatherSummary =
            "$weather $temperatureMax°/$temperatureMin°",
        windSpeed = "Ветер: $windSpeed м/с",
    )

