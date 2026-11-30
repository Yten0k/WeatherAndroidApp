package com.yten0chek.weatherreportandroid.feature.currentweather.ui

import com.yten0chek.weatherreportandroid.core.presentation.BaseUiEffect

sealed interface HomeUiEffect : BaseUiEffect {
    data object OnSettings : HomeUiEffect
    data object OnCitySelect : HomeUiEffect
}