package com.yten0chek.weatherreportandroid.feature.home.ui

import androidx.lifecycle.viewModelScope
import com.yten0chek.weatherreportandroid.core.presentation.BaseViewModel
import com.yten0chek.weatherreportandroid.feature.home.domain.repository.WeatherRepository
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel(val weatherRepository: WeatherRepository) :
    BaseViewModel<HomeUiState, HomeOnAction>() {

    init {
        refresh()
    }

    override fun getInitialUiState(): HomeUiState {
        return HomeUiState(
            isLoading = false,
            city = "Екатеринбург",
        )
    }

    override fun onAction(action: HomeOnAction) {
        when (action) {
            HomeOnAction.OnPlusAction -> {}
            HomeOnAction.OnRefreshAction -> refresh()
        }
    }

    private fun refresh() {
        viewModelScope.launch {
            mutableState.update {
                it.copy(
                    isLoading = true,
                    error = null,
                )
            }
            try {
                val weather = weatherRepository.getWeather(1.1, 1.1)
                mutableState.update {
                    it.copy(
                        isLoading = false,
                        temperature = "${weather.temperature_2m.toInt()}°",
                        weather = weatherParse(weather.weather_code),
                        windSpeed = "${weather.wind_speed_10m}",
                        temperatureMax = "${weather.temperature_2m_max.toInt()}°",
                        temperatureMin = "${weather.temperature_2m_min.toInt()}°",
                    )
                }
            } catch (e: Exception) {
                mutableState.update {
                    it.copy(
                        isLoading = false,
                        error = e.toString(),
                        temperature = null,
                        weather = null,
                        windSpeed = null,
                        temperatureMax = null,
                        temperatureMin = null,
                    )
                }
            }

        }
    }

    private fun weatherParse(weatherCode: Int): String {
        when (weatherCode) {
            1 -> return "Солнечно"
            else -> return "Пасмурно"
        }
    }
}