package com.yten0chek.weatherreportandroid.feature.weatherdaysforcast.ui

import android.util.Log.e
import com.yten0chek.weatherreportandroid.core.presentation.base.BaseViewModel
import com.yten0chek.weatherreportandroid.core.presentation.launch
import com.yten0chek.weatherreportandroid.feature.settings.domain.repository.SettingsRepository
import com.yten0chek.weatherreportandroid.feature.weatherdaysforcast.domain.repository.WeatherDaysForecastRepository
import kotlinx.coroutines.flow.update

class WeatherDaysForecastViewModel(
    private val weatherDaysForecastRepository: WeatherDaysForecastRepository,
    private val settingsRepository: SettingsRepository,
    private val city: String,
    private val latitude: Double,
    private val longitude: Double,
) : BaseViewModel<WeatherDaysForecastUiState, WeatherDaysForecastUiAction>() {

    init {
        mutableState.update { it.putCity(city) }
    }

    override fun getInitialUiState(): WeatherDaysForecastUiState {
        return WeatherDaysForecastUiState(city = "")
    }

    override fun onAction(action: WeatherDaysForecastUiAction) {
        when (action) {
            WeatherDaysForecastUiAction.UiBackAction ->
                mutableState.update { it.goToBack() }

            WeatherDaysForecastUiAction.UiSettingAction ->
                mutableState.update { it.goToSetting() }

            WeatherDaysForecastUiAction.EffectHandled ->
                mutableState.update { it.effectHandled() }

            WeatherDaysForecastUiAction.UiRefreshAction ->
                refresh()
        }
    }

    private fun refresh() {
        launch(
            onError = { e ->
                mutableState.update { it.endLoadingWithError(e) }
            }
        ) {
            mutableState.update { it.startLoading() }
            val settingsResponse = settingsRepository.getUnits()
            mutableState.update { it.putUnit(settingsResponse.temperatureUnit) }
            val weatherDaysForecastResponse = weatherDaysForecastRepository.getForecast(latitude,longitude)
            mutableState.update { it.endLoadingWithData(weatherDaysForecastResponse) }
        }
    }
}