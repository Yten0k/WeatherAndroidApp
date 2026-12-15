package com.yten0chek.weatherreportandroid.feature.currentweather.ui

import com.yten0chek.weatherreportandroid.core.presentation.toUserMessage
import com.yten0chek.weatherreportandroid.feature.currentweather.domain.model.DayPartWeather
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.TemperatureUnit
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.WindSpeedUnit

fun HomeUiState.putCity(city: String): HomeUiState = copy(city = city)

fun HomeUiState.putUnits(
    temperatureUnit: TemperatureUnit,
    windSpeedUnit: WindSpeedUnit
): HomeUiState = copy(temperatureUnit = temperatureUnit, windSpeedUnit = windSpeedUnit)

fun HomeUiState.startLoading(): HomeUiState =
    copy(isLoading = true, error = null, dayPartsWeather = null)

fun HomeUiState.endLoadingWithError(error: Throwable): HomeUiState =
    copy(
        isLoading = false,
        error = error.toUserMessage(),
        temperature = "—",
        windSpeed = "Ветер: —",
        weatherSummary = "Нет данных",
        precipitation = "Нет данных",
        dayPartsWeather = null
    )

fun HomeUiState.endLoadingWithData(
    temperature: Double,
    windSpeed: Double,
    temperatureMax: Double,
    temperatureMin: Double,
    weather: String,
    precipitation: Double,
    dayPartsWeather: List<DayPartWeather>,
): HomeUiState =
    copy(
        isLoading = false,
        temperature = "${(this.temperatureUnit.temperatureParser(temperature)).toInt()}°",
        weatherSummary =
            "$weather ${(this.temperatureUnit.temperatureParser(temperatureMax)).toInt()}°" +
                    "/${(this.temperatureUnit.temperatureParser(temperatureMin)).toInt()}°",
        windSpeed = "Ветер: ${windSpeed * this.windSpeedUnit.windSpeedParser()} ",
        precipitation = "Уровень осадков: $precipitation мм",
        dayPartsWeather = dayPartsWeather.map { part ->
            PartsWeather(
                time = part.time,
                temperatureMax = "${(this.temperatureUnit.temperatureParser(part.temperatureMax )).toInt()}°",
                temperatureMin = "${(this.temperatureUnit.temperatureParser(part.temperatureMin)).toInt()}°",
                weather = part.weather,
            )
        }
    )

fun HomeUiState.goToSettings(): HomeUiState = copy(effect = HomeUiEffect.OnSettings)

fun HomeUiState.goToCitySelect(): HomeUiState = copy(effect = HomeUiEffect.OnCitySelect)

fun HomeUiState.goToForecast() : HomeUiState = copy(effect = HomeUiEffect.OnForecast)

fun HomeUiState.effectHandled(): HomeUiState = copy(effect = null)

fun TemperatureUnit.temperatureParser(temperature: Double): Double = when (this) {
    TemperatureUnit.CELSIUS -> temperature
    TemperatureUnit.FAHRENHEIT -> (temperature*1.8)+32
}

fun WindSpeedUnit.windSpeedParser(): Double = when (this) {
    WindSpeedUnit.KILOMETERS_PER_HOUR -> 1.0
    WindSpeedUnit.METERS_PER_SECOND -> 0.278
}
