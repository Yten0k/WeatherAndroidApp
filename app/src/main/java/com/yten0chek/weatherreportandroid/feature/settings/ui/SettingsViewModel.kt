package com.yten0chek.weatherreportandroid.feature.settings.ui

import androidx.lifecycle.viewModelScope
import com.yten0chek.weatherreportandroid.core.presentation.BaseViewModel
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.SettingsUnits
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.TemperatureConsts
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.WindSpeedConsts
import com.yten0chek.weatherreportandroid.feature.settings.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SettingsViewModel(
    private val repository: SettingsRepository,
    private val onBackAction: () -> Unit
) :
    BaseViewModel<SettingsUiState, SettingsOnAction>() {
    init {
        getUnits()
    }

    override fun getInitialUiState(): SettingsUiState {
        return SettingsUiState(
            windSpeedUnit = WindSpeedConsts.KILOMETERS_PER_HOUR,
            temperatureUnit = TemperatureConsts.CELSIUS,
        )
    }

    override fun onAction(action: SettingsOnAction) {
        when (action) {
            SettingsOnAction.OnBackAction -> onBackAction()

            is SettingsOnAction.OnWindSpeedSelect -> {
                mutableState.update {
                    it.selectWindSpeedUnit(
                        action.unit
                    )
                }
                viewModelScope.launch {
                    repository.putWindSpeedUnit(action.unit)
                }
            }

            is SettingsOnAction.OnTemperatureUnitSelect -> {
                mutableState.update {
                    it.selectTemperatureUnit(
                        action.unit
                    )
                }
                viewModelScope.launch {
                    repository.putTemperatureUnit(action.unit)
                }
            }
        }
    }
    fun getUnits() {
        viewModelScope.launch {
            val response = repository.getUnits()
            mutableState.update {
                it.selectTemperatureUnit(response.temperatureUnit)
                    .selectWindSpeedUnit(response.windSpeedUnit)
            }
        }
    }
}