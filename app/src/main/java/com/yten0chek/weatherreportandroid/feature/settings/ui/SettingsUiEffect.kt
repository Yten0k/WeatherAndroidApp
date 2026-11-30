package com.yten0chek.weatherreportandroid.feature.settings.ui

import com.yten0chek.weatherreportandroid.core.presentation.BaseUiEffect

sealed interface SettingsUiEffect : BaseUiEffect {
    data object OnBack : SettingsUiEffect
}