package com.yten0chek.weatherreportandroid.feature.settings.ui

import com.yten0chek.weatherreportandroid.core.presentation.toUserMessage
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.TemperatureUnit
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.WindSpeedUnit

fun SettingsUiState.selectTemperatureUnit(unit : TemperatureUnit) : SettingsUiState =
    copy(temperatureUnit = unit)

fun SettingsUiState.selectWindSpeedUnit(unit : WindSpeedUnit) : SettingsUiState =
    copy(windSpeedUnit = unit)

fun SettingsUiState.selectTemperatureNWindSpeedUnit(
    temperatureUnit : TemperatureUnit,
    windSpeedUnit : WindSpeedUnit,
) : SettingsUiState =
    copy(
        temperatureUnit = temperatureUnit,
        windSpeedUnit = windSpeedUnit)

fun SettingsUiState.endLaunchWithError(e : Throwable) : SettingsUiState = copy(error = e.toUserMessage())

fun SettingsUiState.snackBarErrorHandle() : SettingsUiState = copy(error = null)

fun SettingsUiState.goToBack() : SettingsUiState = copy(effect = SettingsUiEffect.OnBack)

fun SettingsUiState.effectHandled() : SettingsUiState = copy(effect = null)
