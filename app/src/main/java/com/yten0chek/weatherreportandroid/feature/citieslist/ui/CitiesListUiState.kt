package com.yten0chek.weatherreportandroid.feature.citieslist.ui

import com.yten0chek.weatherreportandroid.core.presentation.base.BaseUiState
import com.yten0chek.weatherreportandroid.feature.citieslist.domain.model.FavoriteCityList

data class CitiesListUiState(
    val input : String = "",
    val isLoading : Boolean = false,
    val error : String? = null,
    val citiesList : List<FavoriteCityList>? = null,
    val effect: CitiesListUiEffect? = null
): BaseUiState
