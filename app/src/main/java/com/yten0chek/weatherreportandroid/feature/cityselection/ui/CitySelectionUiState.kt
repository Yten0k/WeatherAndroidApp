package com.yten0chek.weatherreportandroid.feature.cityselection.ui

import com.yten0chek.weatherreportandroid.core.presentation.base.BaseUiState
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.TemperatureUnit

data class CitySelectionUiState(
    val cities: List<CityCardState> = emptyList(),
    val effect: CitySelectionUiEffect? = null,
    val temperatureUnit: TemperatureUnit = TemperatureUnit.CELSIUS,
    val snackbarError : String? = null,
    ) : BaseUiState

data class CityCardState(
    val id: Long,
    val name: String,
    val isDefault: Boolean,
    val latitude: Double,
    val longitude: Double,
    val temperature: String,
    val weather: String,
    val isLoading: Boolean,
    val error: String? = null,
)