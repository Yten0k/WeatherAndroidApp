package com.yten0chek.weatherreportandroid.feature.currentweather.ui

import com.yten0chek.weatherreportandroid.core.presentation.BaseUiState

data class HomeUiState(
    val error: String? = null,
    val isLoading: Boolean,
    val city: String,
    val temperature: String,
    val windSpeed: String,
    val weatherSummary : String,
    val effect : HomeUiEffect? = null,
) : BaseUiState
