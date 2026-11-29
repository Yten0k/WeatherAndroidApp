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
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.yten0chek.weatherreportandroid.R
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.TemperatureConsts
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.WindSpeedConsts


@Composable
fun SettingsScreen(
    state: SettingsUiState,
    onAction: (SettingsOnAction) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .background(Color.White)
    ) {
        Scaffold(
            topBar = {
                TopBar(onAction)
            }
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
fun TopBar(onAction: (SettingsOnAction) -> Unit) {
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
                .clickable(onClick = { onAction(SettingsOnAction.OnBackAction) })
                .padding(horizontal = 6.dp),
            color = MaterialTheme.colorScheme.onBackground
        )

    }
}

@Composable
fun MainContent(
    temperatureUnit: TemperatureConsts,
    windSpeedUnit: WindSpeedConsts,
    onAction: (SettingsOnAction) -> Unit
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
    tempUnit: TemperatureConsts,
    onAction: (SettingsOnAction) -> Unit,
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
            TemperatureConsts.entries.forEach { unit ->
                val selected = tempUnit == unit

                Row(
                    modifier = Modifier.selectable(
                        selected = selected,
                        onClick = {
                            onAction(SettingsOnAction.OnTemperatureUnitSelect(unit))
                        }
                    ),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = selected,
                        onClick = {
                            onAction(SettingsOnAction.OnTemperatureUnitSelect(unit))
                        }
                    )

                    Text(
                        text = when (unit) {
                            TemperatureConsts.CELSIUS -> stringResource(R.string.celsius)
                            TemperatureConsts.FAHRENHEIT -> stringResource(R.string.fahrenheit)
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
    tempUnit: WindSpeedConsts,
    onAction: (SettingsOnAction) -> Unit,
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
            WindSpeedConsts.entries.forEach { unit ->
                val selected = tempUnit == unit

                Row(
                    modifier = Modifier.selectable(
                        selected = selected,
                        onClick = {
                            onAction(SettingsOnAction.OnWindSpeedSelect(unit))
                        }
                    ),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = selected,
                        onClick = {
                            onAction(SettingsOnAction.OnWindSpeedSelect(unit))
                        }
                    )

                    Text(
                        text = when (unit) {
                            WindSpeedConsts.METERS_PER_SECOND -> stringResource(R.string.meters_per_second)
                            WindSpeedConsts.KILOMETERS_PER_HOUR -> stringResource(R.string.kilometers_per_hour)
                        },
                        fontSize = 20.sp
                    )
                }
            }
        }
    }
}
