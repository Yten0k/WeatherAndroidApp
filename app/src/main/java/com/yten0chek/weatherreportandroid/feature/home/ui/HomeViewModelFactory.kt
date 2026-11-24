package com.yten0chek.weatherreportandroid.feature.home.ui

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.yten0chek.weatherreportandroid.feature.home.domain.repository.WeatherRepository

fun homeViewModelFactory(repository: WeatherRepository): ViewModelProvider.Factory =
    viewModelFactory {
        initializer {
            HomeViewModel(repository)
        }
    }