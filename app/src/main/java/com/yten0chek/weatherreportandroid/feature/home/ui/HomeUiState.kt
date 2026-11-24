package com.yten0chek.weatherreportandroid.feature.home.ui

import com.yten0chek.weatherreportandroid.core.presentation.BaseUiState

data class HomeUiState(
    val error: String? = null,
    val isLoading: Boolean,
    val city: String,
    val temperature: String? = null,
    val windSpeed: String? = null,
    val weatherNow: String? = null,
    val temperatureMin: String? = null,
    val temperatureMax: String? = null,
    val weather: String? = null,
) : BaseUiState
