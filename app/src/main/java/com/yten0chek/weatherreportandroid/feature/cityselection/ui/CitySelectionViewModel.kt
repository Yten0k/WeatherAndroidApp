package com.yten0chek.weatherreportandroid.feature.cityselection.ui

import android.util.Log.e
import com.yten0chek.weatherreportandroid.core.presentation.BaseViewModel
import com.yten0chek.weatherreportandroid.core.presentation.launch
import com.yten0chek.weatherreportandroid.core.presentation.launchSafe
import com.yten0chek.weatherreportandroid.feature.cityselection.domain.repository.CitySelectionRepository
import com.yten0chek.weatherreportandroid.feature.currentweather.domain.repository.WeatherRepository
import com.yten0chek.weatherreportandroid.feature.settings.domain.repository.SettingsRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.update
import javax.inject.Inject

class CitySelectionViewModel @Inject constructor(
    val citySelectionRepository: CitySelectionRepository,
    val settingsRepository: SettingsRepository,
    val weatherRepository: WeatherRepository,
) : BaseViewModel<CitySelectionUiState, CitySelectionUiAction>() {

    private var refreshJob: Job? = null

    override fun getInitialUiState(): CitySelectionUiState {
        return CitySelectionUiState()
    }

    override fun onAction(action: CitySelectionUiAction) {
        when (action) {
            is CitySelectionUiAction.UiRefresh -> {
                localRefresh(action.id)
            }

            is CitySelectionUiAction.UiCityDelete -> deleteCity(action.id)
            is CitySelectionUiAction.UiSetDefault -> setDefault(action.id)
            CitySelectionUiAction.UiAllRefresh -> refresh()

            is CitySelectionUiAction.UiCitySelect -> {
                mutableState.update { it.goToCity(action.id) }
            }

            CitySelectionUiAction.UiSettings -> {
                mutableState.update { it.goToSettings() }
            }

            CitySelectionUiAction.UiCityList -> {
                mutableState.update { it.goToCityList() }
            }

            CitySelectionUiAction.EffectHandled -> {
                mutableState.update { it.effectHandled() }
            }

            CitySelectionUiAction.SnackBarHandled ->{
                mutableState.update { it.snackBarErrorHandle() }
            }
        }
    }


    private fun refresh() {
        if (refreshJob?.isCompleted ?: true) {
            refreshJob = launch(
                onError = { error ->
                    mutableState.update { it.endAllLoadingWithError(error) }
                }
            ) {
                mutableState.update { it.getUnit(settingsRepository.getUnits().temperatureUnit) }
                mutableState.update { it.startAllLoading() }

                val cities = citySelectionRepository.getFavorite()

                mutableState.update { it.endPlaceLoadingWithData(cities) }

                cities.forEach { city ->
                    launchSafe(
                        onError = { error ->
                            mutableState.update {
                                it.endOneWeatherLoadingWithError(city.id, error)
                            }
                        }
                    ) {
                        val weather = weatherRepository.getWeather(
                            city.latitude,
                            city.longitude,
                            true,
                        )
                        mutableState.update {
                            it.endOneWeatherLoadingWithData(city.id, weather)
                        }
                    }
                }
            }
        }
    }

    private fun localRefresh(id: Long) {
        if (refreshJob?.isCompleted ?: true) {
            refreshJob = launch(
                onError = { e ->
                    mutableState.update {
                        it.endOneWeatherLoadingWithError(id, e)
                    }
                }
            ) {
                val city = mutableState.value.cities
                    .firstOrNull { it.id == id }
                    ?: return@launch

                mutableState.update { it.startOneLoading(id) }

                val weather = weatherRepository.getWeather(
                    city.latitude,
                    city.longitude,
                    true
                )

                mutableState.update {
                    it.endOneWeatherLoadingWithData(id, weather)
                }
            }
        }
    }

    private fun deleteCity(id: Long) {
        launch(
            onError = { e->
                mutableState.update { it.errorDuringDeleteCity(e) }
            }
        ) {
            citySelectionRepository.deleteFavourite(id)
            mutableState.update { it.deleteCity(id) }
        }
    }

    private fun setDefault(id: Long) {
        launch(
            onError = { e ->
                mutableState.update { it.errorDuringSetDefault(e) }
            }
        ) {
            citySelectionRepository.putDefault(id)
            mutableState.update { it.setDefault(id) }
        }
    }
}