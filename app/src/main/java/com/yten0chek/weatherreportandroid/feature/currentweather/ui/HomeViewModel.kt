package com.yten0chek.weatherreportandroid.feature.currentweather.ui

import android.util.Log.e
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewModelScope
import com.yten0chek.weatherreportandroid.R
import com.yten0chek.weatherreportandroid.core.presentation.BaseViewModel
import com.yten0chek.weatherreportandroid.core.presentation.launchSafe
import com.yten0chek.weatherreportandroid.feature.currentweather.domain.repository.WeatherRepository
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
            temperature = "—",
            windSpeed = "Ветер: —",
            weatherSummary = "Нет данных",
        )
    }

    override fun onAction(action: HomeOnAction) {
        when (action) {
            HomeOnAction.OnRefreshAction -> refresh()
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
            val weather = weatherRepository.getWeather(56.8333, 60.5833)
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