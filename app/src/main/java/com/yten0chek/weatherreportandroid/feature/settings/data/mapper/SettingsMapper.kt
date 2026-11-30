package com.yten0chek.weatherreportandroid.feature.settings.data.mapper

import android.health.connect.datatypes.units.Temperature
import com.yten0chek.weatherreportandroid.feature.settings.data.local.dto.SettingsUnitsDto
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.SettingsUnits
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.TemperatureUnit
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.WindSpeedUnit

private const val CELSIUS_FILE_NAME = "celsius"
private const val FAHRENHEIT_FILE_NAME = "fahrenheit"

private const val KMH = "kilometers_per_hour"
private const val MS = "meter_per_second"

private const val EXCEPTION_TEXT = "wrong type"

fun TemperatureUnit.fromTConstToString(): String = when (this) {
    TemperatureUnit.CELSIUS -> CELSIUS_FILE_NAME
    TemperatureUnit.FAHRENHEIT -> FAHRENHEIT_FILE_NAME
}

fun WindSpeedUnit.fromWSConstToString(): String {
    return when (this) {
        WindSpeedUnit.KILOMETERS_PER_HOUR -> KMH
        WindSpeedUnit.METERS_PER_SECOND -> MS
    }
}

fun SettingsUnitsDto.toDomain(): SettingsUnits = SettingsUnits(
    temperatureUnit = temperatureToDomain(this.temperature),
    windSpeedUnit = windSpeedToDomain(this.windSpeed),
)

fun temperatureToDomain(temperature: String?): TemperatureUnit {
    return temperature?.let {
        when (it) {
            CELSIUS_FILE_NAME -> TemperatureUnit.CELSIUS
            FAHRENHEIT_FILE_NAME -> TemperatureUnit.FAHRENHEIT
            else -> throw Exception(EXCEPTION_TEXT)
        }
    }?: throw Exception(EXCEPTION_TEXT)
}

fun windSpeedToDomain(windSpeed: String?): WindSpeedUnit {
    return windSpeed?.let {
        when (it) {
            KMH -> WindSpeedUnit.KILOMETERS_PER_HOUR
            MS -> WindSpeedUnit.METERS_PER_SECOND
            else -> throw Exception(EXCEPTION_TEXT)
        }
    } ?: throw Exception(EXCEPTION_TEXT)
}
