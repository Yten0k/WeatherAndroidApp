package com.yten0chek.weatherreportandroid.feature.citieslist.ui

import com.yten0chek.weatherreportandroid.core.presentation.BaseUiAction
import com.yten0chek.weatherreportandroid.feature.settings.ui.SettingsUiAction

sealed interface CitiesListUiAction : BaseUiAction {
    data object UiBackAction : CitiesListUiAction

    data class UiInputAction(val input: String) : CitiesListUiAction

    data class UiAddFavorite(val id: Long) : CitiesListUiAction

    data object SnackBarHandled : CitiesListUiAction

    data object EffectHandled : CitiesListUiAction
}