package com.yten0chek.weatherreportandroid.app.di

import androidx.lifecycle.ViewModelProvider
import com.yten0chek.weatherreportandroid.feature.currentweather.data.remote.FakeWeatherRemoteDataSource
import com.yten0chek.weatherreportandroid.feature.currentweather.data.repository.WeatherRepositoryImpl
import com.yten0chek.weatherreportandroid.feature.currentweather.domain.repository.WeatherRepository
import com.yten0chek.weatherreportandroid.feature.currentweather.ui.homeViewModelFactory

class AppContainer {
    private val weatherRepository: WeatherRepository =
        WeatherRepositoryImpl(FakeWeatherRemoteDataSource())

    val homeViewModelFactory: ViewModelProvider.Factory =
        homeViewModelFactory(repository = weatherRepository)
}