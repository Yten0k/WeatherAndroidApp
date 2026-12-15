package com.yten0chek.weatherreportandroid.feature.cityselection.ui

sealed interface CitySelectionUiEffect {
    data class OnSelectCity(val id : Long) : CitySelectionUiEffect
    data object OnSettings : CitySelectionUiEffect
    data object OnCityList : CitySelectionUiEffect
}