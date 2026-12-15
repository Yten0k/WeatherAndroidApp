package com.yten0chek.weatherreportandroid.feature.weatherdaysforcast.ui

import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory

@AssistedFactory
interface WeatherDaysForecastViewModelAssistedFactory {
    fun create(
        city: String,
        @Assisted("latitude") latitude: Double,
        @Assisted("longitude") longitude: Double
    ): WeatherDaysForecastViewModelFactory
}