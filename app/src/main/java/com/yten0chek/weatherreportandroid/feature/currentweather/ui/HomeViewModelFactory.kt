package com.yten0chek.weatherreportandroid.feature.currentweather.ui

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.yten0chek.weatherreportandroid.feature.currentweather.domain.repository.WeatherRepository
import javax.inject.Inject

class HomeViewModelFactory @Inject constructor(
    private val repository: WeatherRepository
) {
    fun homeViewModelFactory(
        onOpenCitiSelection: () -> Unit
    ): ViewModelProvider.Factory =
        viewModelFactory {
            initializer {
                HomeViewModel(repository, onOpenCitiSelection)
            }
        }
}

