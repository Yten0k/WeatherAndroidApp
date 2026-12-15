package com.yten0chek.weatherreportandroid.feature.cityselection.ui

import com.yten0chek.weatherreportandroid.core.presentation.base.BaseUiAction

sealed interface CitySelectionUiAction : BaseUiAction {
    data class UiCitySelect(val id : Long) : CitySelectionUiAction

    data class UiCityDelete(val id : Long) : CitySelectionUiAction

    data class UiSetDefault(val id : Long) : CitySelectionUiAction

    data class UiRefresh(val id : Long) : CitySelectionUiAction

    data object UiAllRefresh : CitySelectionUiAction

    data object UiCityList : CitySelectionUiAction

    data object UiSettings : CitySelectionUiAction

    data object EffectHandled : CitySelectionUiAction

    data object SnackBarHandled : CitySelectionUiAction
}