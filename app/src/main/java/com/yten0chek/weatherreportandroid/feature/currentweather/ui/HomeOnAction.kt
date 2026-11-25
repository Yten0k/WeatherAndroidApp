package com.yten0chek.weatherreportandroid.feature.currentweather.ui

import com.yten0chek.weatherreportandroid.core.presentation.BaseOnAction

sealed interface HomeOnAction : BaseOnAction {
    data object OnRefreshAction : HomeOnAction
}