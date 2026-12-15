package com.yten0chek.weatherreportandroid.core.presentation.parsers

import com.yten0chek.weatherreportandroid.feature.settings.domain.model.TemperatureUnit
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.WindSpeedUnit

fun TemperatureUnit.temperatureParser(temperature: Double): Double = when (this) {
    TemperatureUnit.CELSIUS -> temperature
    TemperatureUnit.FAHRENHEIT -> (temperature*1.8)+32
}

fun WindSpeedUnit.windSpeedParser(): Double = when (this) {
    WindSpeedUnit.KILOMETERS_PER_HOUR -> 1.0
    WindSpeedUnit.METERS_PER_SECOND -> 0.278
}