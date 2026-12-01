package com.yten0chek.weatherreportandroid.feature.settings.ui

sealed interface SettingsUiEffect {
    data object OnBack : SettingsUiEffect
}