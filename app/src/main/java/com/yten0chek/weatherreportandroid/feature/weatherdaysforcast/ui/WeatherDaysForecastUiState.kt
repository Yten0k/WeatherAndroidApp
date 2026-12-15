package com.yten0chek.weatherreportandroid.feature.weatherdaysforcast.ui

import com.yten0chek.weatherreportandroid.core.presentation.base.BaseUiState
import com.yten0chek.weatherreportandroid.feature.citieslist.domain.model.City
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.TemperatureUnit

data class UiDayForecast(
    val dayName : String,
    val temperatureMax : String,
    val temperatureMin: String,
    val weather : String,
)
data class WeatherDaysForecastUiState(
    val city: String,
    val error : String? = null,
    val days : List<UiDayForecast> = emptyList(),
    val isLoading : Boolean = false,
    val temperatureUnit: TemperatureUnit = TemperatureUnit.CELSIUS,
    val effect: WeatherDaysForecastUiEffect? = null
): BaseUiState