package com.yten0chek.weatherreportandroid.feature.settings.ui

import com.yten0chek.weatherreportandroid.core.presentation.base.BaseUiAction
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.TemperatureUnit
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.WindSpeedUnit

sealed interface SettingsUiAction : BaseUiAction {
    data class UiWindSpeedSelect(val unit: WindSpeedUnit) : SettingsUiAction

    data class UiTemperatureUnitSelect(val unit: TemperatureUnit) : SettingsUiAction

    data object UiBackAction : SettingsUiAction
    data object EffectHandled : SettingsUiAction
    data object SnackBarHandled : SettingsUiAction
}