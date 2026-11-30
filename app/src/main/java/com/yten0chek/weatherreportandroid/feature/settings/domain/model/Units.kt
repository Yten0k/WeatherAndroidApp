package com.yten0chek.weatherreportandroid.feature.settings.domain.model

private const val CELSIUS_FILE_NAME = "celsius"
private const val FAHRENHEIT_FILE_NAME = "fahrenheit"

enum class TemperatureUnit(
    val toDataStore: String,
) {
    CELSIUS(CELSIUS_FILE_NAME),
    FAHRENHEIT(FAHRENHEIT_FILE_NAME);

    companion object {
        fun fromString(name: String?): TemperatureUnit =
            entries.firstOrNull { it.toDataStore == name } ?: throw Exception()
    }
}

private const val KMH = "kilometers_per_hour"
private const val MS = "meter_per_second"

enum class WindSpeedUnit(
    val toDataStore: String,
) {
    KILOMETERS_PER_HOUR(KMH),
    METERS_PER_SECOND(MS);

    companion object {
        fun fromString(name: String?): WindSpeedUnit =
            entries.firstOrNull { it.toDataStore == name } ?: throw Exception()
    }
}