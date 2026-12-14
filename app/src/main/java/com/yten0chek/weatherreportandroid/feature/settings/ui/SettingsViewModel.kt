package com.yten0chek.weatherreportandroid.feature.settings.ui

import android.util.Log.e
import com.yten0chek.weatherreportandroid.core.presentation.BaseViewModel
import com.yten0chek.weatherreportandroid.core.presentation.launch
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.TemperatureUnit
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.WindSpeedUnit
import com.yten0chek.weatherreportandroid.feature.settings.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.update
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

            SettingsUiAction.SnackBarHandled -> mutableState.update { it.snackBarErrorHandle() }


            is SettingsUiAction.UiWindSpeedSelect -> {
                launch(
                    onError = { e->
                        mutableState.update { it.endLaunchWithError(e) }
                    }
                ) {
                    repository.putWindSpeedUnit(action.unit)
                    mutableState.update {
                        it.selectWindSpeedUnit(
                            action.unit
                        )
                    }
                }
            }

            is SettingsUiAction.UiTemperatureUnitSelect -> {
                launch(
                    onError = { e->
                        mutableState.update { it.endLaunchWithError(e) }
                    }
                ) {
                    repository.putTemperatureUnit(action.unit)
                    mutableState.update {
                        it.selectTemperatureUnit(
                            action.unit
                        )
                    }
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