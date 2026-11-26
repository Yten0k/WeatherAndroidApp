package com.yten0chek.weatherreportandroid.app.di

import androidx.lifecycle.ViewModelProvider
import com.yten0chek.weatherreportandroid.feature.currentweather.data.remote.WeatherApiDataSource
import com.yten0chek.weatherreportandroid.feature.currentweather.data.remote.WeatherRemoteDataSource
import com.yten0chek.weatherreportandroid.feature.currentweather.data.repository.WeatherRepositoryImpl
import com.yten0chek.weatherreportandroid.feature.currentweather.domain.repository.WeatherRepository
import com.yten0chek.weatherreportandroid.feature.currentweather.ui.homeViewModelFactory

class AppContainer {

    private val remoteDataSource: WeatherRemoteDataSource = WeatherApiDataSource()

    private val weatherRepository: WeatherRepository =
        WeatherRepositoryImpl(remoteDataSource)
    val homeViewModelFactory: ViewModelProvider.Factory =
        homeViewModelFactory(repository = weatherRepository)

}