package com.yten0chek.weatherreportandroid.feature.settings.data.mapper

import com.yten0chek.weatherreportandroid.feature.settings.data.local.dto.SettingsUnitsDto
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.SettingsUnits
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.TemperatureUnit
import com.yten0chek.weatherreportandroid.feature.settings.domain.model.WindSpeedUnit

fun SettingsUnitsDto.toDomain(): SettingsUnits = SettingsUnits(
    temperatureUnit = TemperatureUnit.fromString(this.temperature),
    windSpeedUnit = WindSpeedUnit.fromString(this.windSpeed),
)