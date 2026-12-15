package com.yten0chek.weatherreportandroid.feature.weatherdaysforcast.ui

sealed interface WeatherDaysForecastUiEffect {
    data object OnSettings : WeatherDaysForecastUiEffect
    data object OnBack : WeatherDaysForecastUiEffect
}