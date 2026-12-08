package com.yten0chek.weatherreportandroid.feature.currentweather.ui

import androidx.lifecycle.viewModelScope
import com.yten0chek.weatherreportandroid.core.presentation.BaseViewModel
import com.yten0chek.weatherreportandroid.core.presentation.launch
import com.yten0chek.weatherreportandroid.core.presentation.launchSafe
import com.yten0chek.weatherreportandroid.feature.currentweather.domain.repository.WeatherRepository
import kotlinx.coroutines.flow.update

private const val DEFAULT_LATITUDE = 56.8333
private const val DEFAULT_LONGITUDE = 60.5833

class HomeViewModel(
    private val weatherRepository: WeatherRepository,
    private val city : String,
) :
    BaseViewModel<HomeUiState, HomeUiAction>() {

    init {
        mutableState.update { it.putCity(city) }
        refresh()
    }

    override fun getInitialUiState(): HomeUiState {
        return HomeUiState(
            isLoading = false,
            temperature = "—",
            city = "",
            windSpeed = "Ветер: —",
            weatherSummary = "Нет данных",
            precipitation = "Нет данных"
        )
    }

    override fun onAction(action: HomeUiAction) {
        when (action) {
            HomeUiAction.UiRefreshAction -> refresh()
            HomeUiAction.UiOpenCitySelectionAction -> mutableState.update { it.goToCitySelect() }
            HomeUiAction.UiBackAction -> mutableState.update { it.goToSettings() }
            HomeUiAction.EffectHandled -> mutableState.update { it.effectHandled() }
        }
    }

    private fun refresh() {
        launch(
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
            val dayWeather = weatherRepository.getHourlyWeather(DEFAULT_LATITUDE, DEFAULT_LONGITUDE)
            mutableState.update {
                it.endLoadingWithData(
                    temperature = weather.temperature,
                    windSpeed = weather.windSpeed,
                    temperatureMax = weather.temperatureMax,
                    temperatureMin = weather.temperatureMin,
                    weather = weather.weather,
                    precipitation = weather.precipitation,
                    dayPartsWeather = dayWeather.dayWeather
                )
            }
        }
    }
}