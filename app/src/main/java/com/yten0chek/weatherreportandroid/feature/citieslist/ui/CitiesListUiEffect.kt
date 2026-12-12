package com.yten0chek.weatherreportandroid.feature.citieslist.ui

sealed interface CitiesListUiEffect {
    data object OnBack : CitiesListUiEffect
}