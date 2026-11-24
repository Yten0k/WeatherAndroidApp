package com.yten0chek.weatherreportandroid.app.di

import androidx.lifecycle.ViewModelProvider
import com.yten0chek.weatherreportandroid.feature.home.data.remote.FakeRemoteDataSource
import com.yten0chek.weatherreportandroid.feature.home.data.repository.WeatherRepositoryImpl
import com.yten0chek.weatherreportandroid.feature.home.domain.repository.WeatherRepository
import com.yten0chek.weatherreportandroid.feature.home.ui.homeViewModelFactory

class AppContainer {
    private val weatherRepository: WeatherRepository =
        WeatherRepositoryImpl(FakeRemoteDataSource())

    val homeViewModelFactory: ViewModelProvider.Factory =
        homeViewModelFactory(repository = weatherRepository)
}