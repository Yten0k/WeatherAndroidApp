package com.yten0chek.weatherreportandroid.feature.settings.ui

import androidx.lifecycle.viewModelScope
import com.yten0chek.weatherreportandroid.core.presentation.BaseViewModel
import com.yten0chek.weatherreportandroid.core.presentation.launch
import com.yten0chek.weatherreportandroid.core.presentation.launchSafe
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.TemperatureUnit
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.WindSpeedUnit
import com.yten0chek.weatherreportandroid.feature.settings.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

class SettingsViewModel @Inject constructor(
    private val repository: SettingsRepository,
) : BaseViewModel<SettingsUiState, SettingsUiAction>() {
    init {
        getUnits()
    }

    override fun getInitialUiState(): SettingsUiState {
        return SettingsUiState(
            windSpeedUnit = WindSpeedUnit.KILOMETERS_PER_HOUR,
            temperatureUnit = TemperatureUnit.CELSIUS,
        )
    }

    override fun onAction(action: SettingsUiAction) {
        when (action) {
            SettingsUiAction.UiBackAction -> mutableState.update { it.goToBack() }

            SettingsUiAction.EffectHandled -> mutableState.update { it.effectHandled() }


            is SettingsUiAction.UiWindSpeedSelect -> {
                mutableState.update {
                    it.selectWindSpeedUnit(
                        action.unit
                    )
                }
                viewModelScope.launch {
                    repository.putWindSpeedUnit(action.unit)
                }
            }

            is SettingsUiAction.UiTemperatureUnitSelect -> {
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
        launch(
            onError = { e ->
                mutableState.update { it.endLaunchWithError(e) }
            }
        ) {
            val response = repository.getUnits()
            mutableState.update {
                it.selectTemperatureNWindSpeedUnit(
                    temperatureUnit = response.temperatureUnit,
                    windSpeedUnit = response.windSpeedUnit
                )
            }
        }
    }
}