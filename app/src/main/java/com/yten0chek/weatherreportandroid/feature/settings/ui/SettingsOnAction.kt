package com.yten0chek.weatherreportandroid.feature.settings.ui

import com.yten0chek.weatherreportandroid.core.presentation.BaseOnAction
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.TemperatureConsts
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.WindSpeedConsts

sealed interface SettingsOnAction : BaseOnAction {
    data class OnWindSpeedSelect (val unit : WindSpeedConsts) : SettingsOnAction

    data class OnTemperatureUnitSelect(val unit : TemperatureConsts) : SettingsOnAction

    data object OnBackAction : SettingsOnAction
}