package com.yten0chek.weatherreportandroid.feature.currentweather.ui

import androidx.lifecycle.viewModelScope
import com.yten0chek.weatherreportandroid.core.presentation.BaseViewModel
import com.yten0chek.weatherreportandroid.core.presentation.launchSafe
import com.yten0chek.weatherreportandroid.feature.currentweather.domain.repository.WeatherRepository
import kotlinx.coroutines.flow.update

private const val DEFAULT_LATITUDE = 56.8333
private const val DEFAULT_LONGITUDE = 60.5833

class HomeViewModel(
    private val weatherRepository: WeatherRepository,
    private val onOpenCitySelection: () -> Unit
) :
    BaseViewModel<HomeUiState, HomeOnAction>() {

    init {
        refresh()
    }

    override fun getInitialUiState(): HomeUiState {
        return HomeUiState(
            isLoading = false,
            city = "Екатеринбург",
            temperature = "—",
            windSpeed = "Ветер: —",
            weatherSummary = "Нет данных",
        )
    }

    override fun onAction(action: HomeOnAction) {
        when (action) {
            HomeOnAction.OnRefreshAction -> refresh()
            HomeOnAction.OnOpenCitySelectionAction -> onOpenCitySelection()
        }
    }

    private fun refresh() {
        viewModelScope.launchSafe(
            onError = { error ->
                mutableState.update {
                    it.endLoadingWithError(error)
                }
            }
        ) {
            mutableState.update {
                it.startLoading()
            }
            val weather = weatherRepository.getWeather(DEFAULT_LATITUDE, DEFAULT_LONGITUDE)
            mutableState.update {
                it.endLoadingWithData(
                    temperature = weather.temperature.toInt(),
                    windSpeed = weather.windSpeed,
                    temperatureMax = weather.temperatureMax.toInt(),
                    temperatureMin = weather.temperatureMin.toInt(),
                    weather = weather.weather
                )
            }
        }
    }
}