package com.yten0chek.weatherreportandroid.feature.weatherdaysforcast.ui

import com.yten0chek.weatherreportandroid.core.presentation.base.BaseUiAction

sealed interface WeatherDaysForecastUiAction : BaseUiAction {
    data object UiRefreshAction : WeatherDaysForecastUiAction
    data object UiSettingAction : WeatherDaysForecastUiAction
    data object UiBackAction : WeatherDaysForecastUiAction
    data object EffectHandled : WeatherDaysForecastUiAction
}