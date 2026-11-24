package com.yten0chek.weatherreportandroid.feature.home.ui

import com.yten0chek.weatherreportandroid.core.presentation.BaseOnAction

sealed interface HomeOnAction : BaseOnAction {
    data object OnPlusAction : HomeOnAction

    data object OnRefreshAction : HomeOnAction
}