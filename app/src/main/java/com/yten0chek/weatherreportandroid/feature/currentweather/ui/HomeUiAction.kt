package com.yten0chek.weatherreportandroid.feature.currentweather.ui

import com.yten0chek.weatherreportandroid.core.presentation.base.BaseUiAction

sealed interface HomeUiAction : BaseUiAction {
    data object UiOpenCitySelectionAction : HomeUiAction
    data object UiRefreshAction : HomeUiAction
    data object UiSettingsAction : HomeUiAction
    data object UiForecastAction : HomeUiAction
    data object EffectHandled : HomeUiAction
}