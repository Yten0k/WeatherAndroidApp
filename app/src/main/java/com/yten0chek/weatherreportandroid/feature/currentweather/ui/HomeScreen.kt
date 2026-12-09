package com.yten0chek.weatherreportandroid.feature.currentweather.ui

import androidx.compose.ui.res.stringResource
import com.yten0chek.weatherreportandroid.R
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.yten0chek.weatherreportandroid.feature.currentweather.domain.model.DayPart
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.TemperatureUnit
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.WindSpeedUnit

@Composable
fun HomeScreen(
    state: HomeUiState,
    onAction: (HomeUiAction) -> Unit,
) {
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(state.error) {
        state.error?.let { snackbarHostState.showSnackbar(it) }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .background(Color.White)
    ) {
        Scaffold(
            topBar = {
                TopHomeBar(
                    state.city,
                    state.isLoading,
                    state.temperatureUnit,
                    onAction
                )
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

                MainContent(
                    temperature = state.temperature,
                    weatherSummary = state.weatherSummary,
                    windSpeed = state.windSpeed,
                    precipitation = state.precipitation,
                    windSpeedUnit = state.windSpeedUnit,
                    onAction = onAction,
                )

                Spacer(modifier = Modifier.weight(1f))

                DayWeatherCard(
                    dayPartsWeather = state.dayPartsWeather,
                    error = state.error,
                    isLoading = state.isLoading,
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(onClick = {})
                        .padding(vertical = 22.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(R.string.five_day_forecast),
                        fontSize = 22.sp,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            }
        }
    }

}

@Composable
fun TopHomeBar(
    city: String,
    isLoading: Boolean,
    temperatureUnit : TemperatureUnit,
    onAction: (HomeUiAction) -> Unit
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(46.dp)
            .padding(horizontal = 8.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column() {
            Text(
                text = city,
                fontSize = 20.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f),
                color = MaterialTheme.colorScheme.onBackground
            )

            AnimatedVisibility(isLoading) {
                Text(text = stringResource(R.string.weather_loading), color = Color.Gray)
            }
        }



        Row() {
            TemperatureUnitText(temperatureUnit)

            Text(
                text = stringResource(R.string.city_selection),
                fontSize = 24.sp,
                lineHeight = 36.sp,
                modifier = Modifier
                    .clickable(onClick = { onAction(HomeUiAction.UiOpenCitySelectionAction) })
                    .padding(horizontal = 6.dp),
                color = MaterialTheme.colorScheme.onBackground
            )

            Text(
                text = stringResource(R.string.settings),
                fontSize = 24.sp,
                lineHeight = 36.sp,
                modifier = Modifier
                    .clickable(onClick = { onAction(HomeUiAction.UiBackAction) })
                    .padding(horizontal = 6.dp),
                color = MaterialTheme.colorScheme.onBackground
            )
        }

    }
}

@Composable
fun TemperatureUnitText(temperatureUnit: TemperatureUnit){
    when(temperatureUnit){
        TemperatureUnit.CELSIUS -> {}
        TemperatureUnit.FAHRENHEIT -> Text(
            text = stringResource(R.string.fahrenheit_symbol),
            fontSize = 24.sp,
            lineHeight = 36.sp,
            modifier = Modifier.padding(horizontal = 6.dp),
        )
    }
}

@Composable
fun MainContent(
    temperature: String,
    weatherSummary: String,
    windSpeed: String,
    precipitation : String,
    windSpeedUnit: WindSpeedUnit,
    onAction: (HomeUiAction) -> Unit,
) {

    val windSpeedUnitString = when(windSpeedUnit){
        WindSpeedUnit.KILOMETERS_PER_HOUR -> stringResource(R.string.kilometers_per_hour)
        WindSpeedUnit.METERS_PER_SECOND -> stringResource(R.string.meters_per_second)
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 28.dp)
    ) {
        Box(
            modifier = Modifier
                .height(170.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = temperature,
                fontSize = 150.sp,
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .clickable(onClick = { onAction(HomeUiAction.UiRefreshAction) })
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = weatherSummary,
            fontSize = 20.sp,
            lineHeight = 24.sp,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = windSpeed + windSpeedUnitString,
            fontSize = 20.sp,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = precipitation,
            fontSize = 20.sp,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}

@Composable
fun DayWeatherCard(
    dayPartsWeather: List<PartsWeather>?,
    isLoading: Boolean,
    error: String?,
) {
    Card(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
        ),
    ) {
        when {
            isLoading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center,
                ) {
                    CircularProgressIndicator()
                }
            }

            dayPartsWeather == null ->
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = error?:stringResource(R.string.nontypical_error),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.error,
                        textAlign = TextAlign.Center,
                    )
                }

            else -> {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(10.dp)
                        .height(IntrinsicSize.Min),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    dayPartsWeather.forEach { part ->
                        DayPartColumn(
                            time = dayPartLabel(part.time),
                            temperatureMax = part.temperatureMax,
                            temperatureMin = part.temperatureMin,
                            weather = part.weather,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun DayPartColumn(
    time: String,
    temperatureMax: String,
    temperatureMin: String,
    weather: String,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier
            .fillMaxHeight()
            .heightIn(min = 180.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface,
        ),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(
                text = time,
                modifier = Modifier.fillMaxWidth(),
                fontSize = 16.sp,
                lineHeight = 16.sp,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            Text(
                text = temperatureMax,
                modifier = Modifier.fillMaxWidth(),
                fontSize = 20.sp,
                lineHeight = 26.sp,
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurface,
            )

            Text(
                text = temperatureMin,
                modifier = Modifier.fillMaxWidth(),
                fontSize = 18.sp,
                lineHeight = 24.sp,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            Text(
                text = weather,
                modifier = Modifier.fillMaxWidth(),
                fontSize = 26.sp,
                lineHeight = 34.sp,
                textAlign = TextAlign.Center,
            )
        }
    }
}

@Composable
private fun dayPartLabel(part: DayPart): String = when (part) {
    DayPart.MORNING -> stringResource(R.string.morning_time)
    DayPart.DAY -> stringResource(R.string.day_time)
    DayPart.EVENING -> stringResource(R.string.evening_time)
    DayPart.NIGHT -> stringResource(R.string.night_time)
}