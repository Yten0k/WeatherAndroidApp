package com.yten0chek.weatherreportandroid.feature.currentweather.ui

import com.yten0chek.weatherreportandroid.core.presentation.BaseUiState
import com.yten0chek.weatherreportandroid.feature.currentweather.domain.model.DayPart
import com.yten0chek.weatherreportandroid.feature.currentweather.domain.model.DayPartWeather
import com.yten0chek.weatherreportandroid.feature.settings.di.SettingsModule
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.TemperatureUnit
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.WindSpeedUnit

data class PartsWeather(
    val time: DayPart,
    val temperatureMax: String,
    val temperatureMin: String,
    val weather: String,
)

data class HomeUiState(
    val error: String? = null,
    val isLoading: Boolean,
    val city: String,
    val temperature: String,
    val windSpeed: String,
    val weatherSummary : String,
    val precipitation : String,
    val temperatureUnit : TemperatureUnit,
    val windSpeedUnit: WindSpeedUnit,
    val effect : HomeUiEffect? = null,
    val dayPartsWeather: List<PartsWeather>? = null,
) : BaseUiState
