package com.yten0chek.weatherreportandroid.feature.currentweather.ui

import androidx.lifecycle.viewModelScope
import com.yten0chek.weatherreportandroid.core.presentation.BaseViewModel
import com.yten0chek.weatherreportandroid.core.presentation.launch
import com.yten0chek.weatherreportandroid.core.presentation.launchSafe
import com.yten0chek.weatherreportandroid.feature.currentweather.domain.repository.WeatherRepository
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.TemperatureUnit
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.WindSpeedUnit
import com.yten0chek.weatherreportandroid.feature.settings.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.update


class HomeViewModel(
    private val weatherRepository: WeatherRepository,
    private val settingsRepository: SettingsRepository,
    private val city: String,
    private val latitude: Double,
    private val longitude: Double,
) :
    BaseViewModel<HomeUiState, HomeUiAction>() {

    init {
        mutableState.update { it.putCity(city) }
    }

    override fun getInitialUiState(): HomeUiState {
        return HomeUiState(
            isLoading = false,
            temperature = "—",
            city = "",
            windSpeed = "Ветер: —",
            weatherSummary = "Нет данных",
            temperatureUnit = TemperatureUnit.CELSIUS,
            windSpeedUnit = WindSpeedUnit.KILOMETERS_PER_HOUR,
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

            val settingsResponse = settingsRepository.getUnits()
            val weather = weatherRepository.getWeather(latitude, longitude)
            val dayWeather = weatherRepository.getHourlyWeather(latitude, longitude)

            mutableState.update {
                it.putUnits(
                    temperatureUnit = settingsResponse.temperatureUnit,
                    windSpeedUnit = settingsResponse.windSpeedUnit,
                )
            }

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