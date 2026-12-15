package com.yten0chek.weatherreportandroid.feature.weatherdaysforcast.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.yten0chek.weatherreportandroid.feature.currentweather.domain.repository.WeatherRepository
import com.yten0chek.weatherreportandroid.feature.currentweather.ui.HomeViewModel
import com.yten0chek.weatherreportandroid.feature.settings.domain.repository.SettingsRepository
import com.yten0chek.weatherreportandroid.feature.weatherdaysforcast.domain.repository.WeatherDaysForecastRepository
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

class WeatherDaysForecastViewModelFactory @AssistedInject constructor(
    private val weatherDaysForecastRepository: WeatherDaysForecastRepository,
    private val settingsRepository: SettingsRepository,
    @Assisted private val city: String,
    @Assisted("latitude") private val latitude: Double,
    @Assisted("longitude") private val longitude: Double,
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val viewModel =
            WeatherDaysForecastViewModel(
                weatherDaysForecastRepository = weatherDaysForecastRepository,
                settingsRepository = settingsRepository,
                city = city,
                latitude = latitude,
                longitude = longitude
            )
        return viewModel as T
    }
}