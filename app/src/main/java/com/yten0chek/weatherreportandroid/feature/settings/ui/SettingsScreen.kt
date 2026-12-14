package com.yten0chek.weatherreportandroid.feature.settings.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Text
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.yten0chek.weatherreportandroid.R
import com.yten0chek.weatherreportandroid.feature.cityselection.ui.CitySelectionUiAction
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.TemperatureUnit
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.WindSpeedUnit


@Composable
fun SettingsScreen(
    state: SettingsUiState,
    onAction: (SettingsUiAction) -> Unit,
) {
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(state.error) {
        state.error?.let { snackbarHostState.showSnackbar(it) }
        onAction(SettingsUiAction.SnackBarHandled)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .background(Color.White)
    ) {
        Scaffold(
            topBar = {
                TopBar(onAction)
            },
            snackbarHost = { SnackbarHost(snackbarHostState) }
        ) { innerPadding ->

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .safeDrawingPadding()
                    .padding(innerPadding)
                    .background(Color.White)
            ) {
                MainContent(state.temperatureUnit, state.windSpeedUnit, onAction)
            }
        }
    }
}

@Composable
fun TopBar(onAction: (SettingsUiAction) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(46.dp)
            .padding(horizontal = 8.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = stringResource(R.string.settings_title),
            fontSize = 20.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f),
            color = MaterialTheme.colorScheme.onBackground
        )


        Text(
            text = stringResource(R.string.on_back),
            fontSize = 24.sp,
            lineHeight = 36.sp,
            modifier = Modifier
                .clickable(onClick = { onAction(SettingsUiAction.UiBackAction) })
                .padding(horizontal = 6.dp),
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}

@Composable
fun MainContent(
    temperatureUnit: TemperatureUnit,
    windSpeedUnit: WindSpeedUnit,
    onAction: (SettingsUiAction) -> Unit
) {
    TemperatureUnitCard(
        tempUnit = temperatureUnit,
        onAction = onAction
    )
    WindSpeedUnitCard(
        tempUnit = windSpeedUnit,
        onAction = onAction
    )
}

@Composable
fun TemperatureUnitCard(
    tempUnit: TemperatureUnit,
    onAction: (SettingsUiAction) -> Unit,
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Column() {
            Text(
                text = stringResource(R.string.temperature),
                fontSize = 32.sp,
                modifier = Modifier.padding(8.dp)
            )
            TemperatureUnit.entries.forEach { unit ->
                val selected = tempUnit == unit

                Row(
                    modifier = Modifier.selectable(
                        selected = selected,
                        onClick = {
                            onAction(SettingsUiAction.UiTemperatureUnitSelect(unit))
                        }
                    ),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = selected,
                        onClick = {
                            onAction(SettingsUiAction.UiTemperatureUnitSelect(unit))
                        }
                    )

                    Text(
                        text = when (unit) {
                            TemperatureUnit.CELSIUS -> stringResource(R.string.celsius)
                            TemperatureUnit.FAHRENHEIT -> stringResource(R.string.fahrenheit)
                        },
                        fontSize = 20.sp
                    )
                }
            }
        }
    }
}

@Composable
fun WindSpeedUnitCard(
    tempUnit: WindSpeedUnit,
    onAction: (SettingsUiAction) -> Unit,
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Column() {
            Text(
                text = stringResource(R.string.wind_speed),
                fontSize = 32.sp,
                modifier = Modifier.padding(8.dp)
            )
            WindSpeedUnit.entries.forEach { unit ->
                val selected = tempUnit == unit

                Row(
                    modifier = Modifier.selectable(
                        selected = selected,
                        onClick = {
                            onAction(SettingsUiAction.UiWindSpeedSelect(unit))
                        }
                    ),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = selected,
                        onClick = {
                            onAction(SettingsUiAction.UiWindSpeedSelect(unit))
                        }
                    )

                    Text(
                        text = when (unit) {
                            WindSpeedUnit.METERS_PER_SECOND -> stringResource(R.string.meters_per_second)
                            WindSpeedUnit.KILOMETERS_PER_HOUR -> stringResource(R.string.kilometers_per_hour)
                        },
                        fontSize = 20.sp
                    )
                }
            }
        }
    }
}
