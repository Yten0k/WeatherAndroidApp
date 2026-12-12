package com.yten0chek.weatherreportandroid.feature.citieslist.ui

import com.yten0chek.weatherreportandroid.feature.citieslist.domain.model.City
import com.yten0chek.weatherreportandroid.feature.citieslist.domain.model.FavoriteCity

fun CitiesListUiState.input(input: String): CitiesListUiState =
    copy(input = input, isLoading = false, error = null, citiesList = null)

fun CitiesListUiState.startLoading(): CitiesListUiState =
    copy(isLoading = true, error = null, citiesList = null)

fun CitiesListUiState.endLoadingWithProblems(e: Throwable): CitiesListUiState =
    copy(isLoading = false, error = e.toString(), citiesList = null, input = "")

fun CitiesListUiState.endLoadingWithData(list: List<City>): CitiesListUiState =
    copy(
        isLoading = false,
        citiesList = list.map { city ->
            FavoriteCity(
                id = city.id,
                name = city.name,
                displayName = city.region?.let { "${city.name} ${city.country ?: ""}\n(${city.region})" }
                    ?: "${city.name} ${city.country ?: ""}",
                latitude = city.latitude,
                longitude = city.longitude,
            )
        }
    )

fun CitiesListUiState.goToBack(): CitiesListUiState = copy(effect = CitiesListUiEffect.OnBack)

fun CitiesListUiState.effectHandled(): CitiesListUiState = copy(effect = null)