package com.yten0chek.weatherreportandroid.feature.settings.ui

import com.yten0chek.weatherreportandroid.feature.settings.domain.model.TemperatureConsts
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.WindSpeedConsts

fun SettingsUiState.selectTemperatureUnit(unit : TemperatureConsts) : SettingsUiState =
    copy(temperatureUnit = unit)

fun SettingsUiState.selectWindSpeedUnit(unit : WindSpeedConsts) : SettingsUiState =
    copy(windSpeedUnit = unit)