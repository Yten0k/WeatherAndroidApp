package com.yten0chek.weatherreportandroid.feature.currentweather.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.yten0chek.weatherreportandroid.feature.currentweather.domain.repository.WeatherRepository
import com.yten0chek.weatherreportandroid.feature.settings.domain.repository.SettingsRepository
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import javax.inject.Inject

class HomeViewModelFactory @AssistedInject constructor(
    private val weatherRepository: WeatherRepository,
    private val settingsRepository: SettingsRepository,
    @Assisted private val city: String,
    @Assisted("latitude") private val latitude: Double,
    @Assisted("longitude") private val longitude: Double,
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val viewModel =
            HomeViewModel(
                weatherRepository = weatherRepository,
                settingsRepository =  settingsRepository,
                city = city,
                latitude =  latitude,
                longitude = longitude
            )
        return viewModel as T
    }
}

