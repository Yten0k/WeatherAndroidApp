package com.yten0chek.weatherreportandroid.feature.settings.ui

import com.yten0chek.weatherreportandroid.core.presentation.base.BaseUiState
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.TemperatureUnit
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.WindSpeedUnit

data class SettingsUiState(
    val error: String? = null,
    val windSpeedUnit : WindSpeedUnit,
    val temperatureUnit : TemperatureUnit,
    val effect: SettingsUiEffect? = null,
) : BaseUiState