package com.yten0chek.weatherreportandroid.feature.cityselection.ui

import com.yten0chek.weatherreportandroid.feature.cityselection.domain.model.FavoriteCity
import com.yten0chek.weatherreportandroid.feature.currentweather.domain.model.Weather
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.SettingsUnits
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.TemperatureUnit
import kotlin.collections.map

fun CitySelectionUiState.getUnit(temperatureUnit: TemperatureUnit) : CitySelectionUiState = copy(
    temperatureUnit = temperatureUnit
)

fun CitySelectionUiState.startLoading(): CitySelectionUiState = copy(
    cities = cities.map { city ->
        CityCardState(
            id = city.id,
            name = city.name,
            isDefault = city.isDefault,
            latitude = city.latitude,
            longitude = city.longitude,
            temperature = "",
            weather = "",
            isLoading = true,
            error = null,
        )
    }
)

fun CitySelectionUiState.startLocalLoading(id: Long): CitySelectionUiState = copy(
    cities = cities.map { city ->
        if (city.id != id) {
            city
        } else {
            CityCardState(
                id = city.id,
                name = city.name,
                isDefault = city.isDefault,
                latitude = city.latitude,
                longitude = city.longitude,
                temperature = "",
                weather = "",
                isLoading = true,
                error = null,
            )
        }

    }
)

fun CitySelectionUiState.endPlaceLoadingWithData(
    cities: List<FavoriteCity>
) : CitySelectionUiState = copy(
    cities = cities.map { city ->
        CityCardState(
            id = city.id,
            name = city.name,
            isDefault = city.isDefault,
            latitude = city.latitude,
            longitude = city.longitude,
            temperature = "",
            weather = "",
            isLoading = true,
            error = null,
        )
    }
)

fun CitySelectionUiState.endLocalWeatherLoadingWithData(
    id: Long,
    weather: Weather,
): CitySelectionUiState = copy (
    cities = cities.map { city ->
        if (city.id != id)
            city
        else {
            val temperature = when (temperatureUnit) {
                TemperatureUnit.CELSIUS -> weather.temperature
                TemperatureUnit.FAHRENHEIT -> weather.temperature * 1.8 + 32
            }

            city.copy(
                temperature = "${temperature.toInt()}°",
                weather = weather.weather,
                isLoading = false,
                error = null,
            )
        }
    }
)

fun CitySelectionUiState.endLocalWeatherLoadingWithError(
    id: Long,
    error: Throwable,
): CitySelectionUiState = copy(
    cities = cities.map { city ->
        if (city.id != id)
            city
        else {

            city.copy(
                isLoading = false,
                error = error.toString(),
            )
        }
    }
)


fun CitySelectionUiState.endLoadingWithError(
    error: Throwable,
): CitySelectionUiState = copy(
    cities = cities.map { city ->
        if (city.isLoading) {
            city.copy(isLoading = false, error = error.toString())
        } else {
            city
        }
    }
)

fun CitySelectionUiState.setDefault(id: Long): CitySelectionUiState {
    val selected = cities.firstOrNull { it.id == id } ?: return this

    return copy(
        cities = listOf(selected.copy(isDefault = true)) +
                cities.filterNot { it.id == id }.map { it.copy(isDefault = false) }
    )
}

fun CitySelectionUiState.deleteCity(id: Long): CitySelectionUiState =
    copy(cities = cities.filterNot { it.id == id })


fun CitySelectionUiState.goToCity(id: Long) =
    copy(effect = CitySelectionUiEffect.OnSelectCity(id))

fun CitySelectionUiState.goToSettings() =
    copy(effect = CitySelectionUiEffect.OnSettings)

fun CitySelectionUiState.goToCityList() =
    copy(effect = CitySelectionUiEffect.OnCityList)

fun CitySelectionUiState.effectHandled(): CitySelectionUiState =
    copy(effect = null)