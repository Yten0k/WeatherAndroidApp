package com.yten0chek.weatherreportandroid.feature.citieslist.ui

import android.util.Log.e
import com.yten0chek.weatherreportandroid.core.presentation.BaseViewModel
import com.yten0chek.weatherreportandroid.core.presentation.launch
import com.yten0chek.weatherreportandroid.feature.citieslist.domain.model.City
import com.yten0chek.weatherreportandroid.feature.citieslist.domain.model.FavoriteCity
import com.yten0chek.weatherreportandroid.feature.citieslist.domain.repository.GeocodingRepository
import jakarta.inject.Inject
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.update
import kotlin.collections.find

class CitiesListViewModel @Inject constructor(
    private val repository: GeocodingRepository
) : BaseViewModel<CitiesListUiState, CitiesListUiAction>() {

    private var searchJob: Job? = null
    private var saveJob: Job? = null

    override fun getInitialUiState(): CitiesListUiState {
        return CitiesListUiState()
    }

    override fun onAction(action: CitiesListUiAction) {
        when (action) {
            is CitiesListUiAction.UiInputAction -> {
                mutableState.update { it.input(action.input) }
                scheduleSearch(action.input)
            }

            is CitiesListUiAction.UiAddFavorite -> {
                val city = state.value.citiesList?.find { it.id == action.id }
                if (city != null) {
                    addFavorite(city)
                }
            }

            CitiesListUiAction.UiBackAction -> mutableState.update { it.goToBack() }

            CitiesListUiAction.EffectHandled -> mutableState.update { it.effectHandled() }

            CitiesListUiAction.SnackBarHandled -> mutableState.update { it.snackBarErrorHandle() }
        }
    }

    private fun scheduleSearch(input: String) {
        searchJob?.cancel()

        if (input.length < 3) return

        searchJob = launch(
            onError = { e ->
                mutableState.update { it.endLoadingWithProblems(e) }
            }
        ) {
            delay(300L)
            mutableState.update { it.startLoading() }
            val cities = repository.search(input)
            mutableState.update { it.endLoadingWithData(cities) }
        }
    }

    private fun addFavorite(city: FavoriteCity) {

        if (saveJob?.isCompleted ?: true) {
            saveJob = launch(
                onError = { e ->
                    mutableState.update { it.saveError(e) }
                },
            ) {
                repository.addFavorite(city)
                mutableState.update { it.goToBack() }
            }
        }
    }
}