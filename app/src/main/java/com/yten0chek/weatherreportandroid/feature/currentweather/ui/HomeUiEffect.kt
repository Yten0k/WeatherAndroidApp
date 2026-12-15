package com.yten0chek.weatherreportandroid.feature.currentweather.ui

sealed interface HomeUiEffect{
    data object OnSettings : HomeUiEffect
    data object OnCitySelect : HomeUiEffect
    data object OnForecast : HomeUiEffect
}