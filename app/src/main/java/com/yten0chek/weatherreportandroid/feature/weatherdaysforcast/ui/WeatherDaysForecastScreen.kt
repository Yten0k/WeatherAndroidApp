package com.yten0chek.weatherreportandroid.feature.weatherdaysforcast.ui

import android.R.attr.onClick
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.yten0chek.weatherreportandroid.R
import com.yten0chek.weatherreportandroid.feature.currentweather.domain.model.DayWeather
import com.yten0chek.weatherreportandroid.feature.currentweather.ui.HomeUiAction
import com.yten0chek.weatherreportandroid.feature.currentweather.ui.TemperatureUnitText
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.TemperatureUnit

@Composable
@Preview
fun ScreenPreview() {
    val state = WeatherDaysForecastUiState(
        city = "Таганрок",
        days = listOf(
            UiDayForecast(
                dayName = "Сегодня",
                temperatureMax = "-10°",
                temperatureMin = "-14°",
                weather = "🌤️"
            )
        )
    )
    WeatherDaysForecastScreen(state) { }
}

@Composable
fun WeatherDaysForecastScreen(
    state: WeatherDaysForecastUiState,
    onAction: (WeatherDaysForecastUiAction) -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .background(Color.White)
    ) {
        Scaffold(
            topBar = {
                TopWeatherBar(
                    state.city,
                    state.isLoading,
                    state.temperatureUnit,
                    onAction
                )
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .safeDrawingPadding()
                    .padding(innerPadding)
                    .background(Color.White)
            ) {
                AnimatedVisibility(state.isLoading) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }

                MainContent(state.days, state.error)

                Spacer(modifier = Modifier.weight(1f))

                Row() {
                    FloatingActionButton(
                        onClick = { onAction(WeatherDaysForecastUiAction.UiBackAction) },
                        modifier = Modifier
                            .size(56.dp)
                            .padding(8.dp),
                        shape = CircleShape
                    ) {
                        Text(
                            text = stringResource(R.string.on_back_symbol),
                            fontSize = 24.sp
                        )
                    }

                    FloatingActionButton(
                        onClick = { onAction(WeatherDaysForecastUiAction.UiRefreshAction) },
                        modifier = Modifier
                            .width(330.dp)
                            .height(56.dp)
                            .padding(8.dp),
                        shape = CircleShape
                    ) {
                        Text(
                            text = stringResource(R.string.retry),
                            fontSize = 24.sp
                        )
                    }
                }

            }
        }
    }
}


@Composable
private fun TopWeatherBar(
    city: String,
    isLoading: Boolean,
    temperatureUnit: TemperatureUnit,
    onAction: (WeatherDaysForecastUiAction) -> Unit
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
                text = stringResource(R.string.settings),
                fontSize = 24.sp,
                lineHeight = 36.sp,
                modifier = Modifier
                    .clickable(onClick = { onAction(WeatherDaysForecastUiAction.UiSettingAction) })
                    .padding(horizontal = 6.dp),
                color = MaterialTheme.colorScheme.onBackground
            )
        }
    }
}

@Composable
private fun MainContent(
    days: List<UiDayForecast>,
    error: String? = null,
) {

    if (error != null) {
        Card(modifier = Modifier.fillMaxWidth()) {
            Text(error, fontSize = 24.sp, modifier = Modifier.padding(12.dp))
        }
    } else {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            days.forEach { day ->
                DayCard(day)
            }
        }

    }
}

@Composable
private fun DayCard(day: UiDayForecast) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 8.dp)
        ) {
            Text(
                text = day.dayName,
                fontSize = 16.sp
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = day.temperatureMax,
                    fontSize = 36.sp
                )

                Text(
                    text = "—",
                    fontSize = 28.sp
                )

                Text(
                    text = day.temperatureMin,
                    fontSize = 36.sp
                )

                Text(
                    text = day.weather,
                    fontSize = 44.sp
                )
            }
        }
    }
}