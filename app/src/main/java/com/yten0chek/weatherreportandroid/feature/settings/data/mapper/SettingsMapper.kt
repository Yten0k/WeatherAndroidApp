package com.yten0chek.weatherreportandroid.feature.settings.data.mapper

import android.health.connect.datatypes.units.Temperature
import com.yten0chek.weatherreportandroid.feature.settings.data.local.dto.SettingsUnitsDto
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.SettingsUnits
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.TemperatureConsts
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.WindSpeedConsts


fun TemperatureConsts.fromTConstToString(): String = when (this) {
    TemperatureConsts.CELSIUS -> "celsius"
    TemperatureConsts.FAHRENHEIT -> "fahrenheit"
}

fun WindSpeedConsts.fromWSConstToString(): String {
    return when (this) {
        WindSpeedConsts.KILOMETERS_PER_HOUR -> "kilometers_per_hour"
        WindSpeedConsts.METERS_PER_SECOND -> "meter_per_second"
    }
}

fun SettingsUnitsDto.toDomain(): SettingsUnits = SettingsUnits(
    temperatureUnit = temperatureToDomain(this.temperature),
    windSpeedUnit = windSpeedToDomain(this.windSpeed),
)

fun temperatureToDomain(temperature: String?): TemperatureConsts {
    return temperature?.let {
        when (it) {
            "celsius" -> TemperatureConsts.CELSIUS
            "fahrenheit" -> TemperatureConsts.FAHRENHEIT
            else -> throw Exception("wrong type")
        }
    }?: TemperatureConsts.CELSIUS
}

fun windSpeedToDomain(windSpeed: String?): WindSpeedConsts {
    return windSpeed?.let {
        when (it) {
            "kilometers_per_hour" -> WindSpeedConsts.KILOMETERS_PER_HOUR
            "meter_per_second" -> WindSpeedConsts.METERS_PER_SECOND
            else -> throw Exception("wrong type")
        }
    } ?: WindSpeedConsts.KILOMETERS_PER_HOUR
}