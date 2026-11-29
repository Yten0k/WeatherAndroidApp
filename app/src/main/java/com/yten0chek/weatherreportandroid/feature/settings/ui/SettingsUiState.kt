package com.yten0chek.weatherreportandroid.feature.settings.ui

import android.health.connect.datatypes.units.Temperature
import com.yten0chek.weatherreportandroid.core.presentation.BaseOnAction
import com.yten0chek.weatherreportandroid.core.presentation.BaseUiState
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.TemperatureConsts
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.WindSpeedConsts

data class SettingsUiState(
    val error: String? = null,
    val windSpeedUnit : WindSpeedConsts,
    val temperatureUnit : TemperatureConsts,
) : BaseUiState