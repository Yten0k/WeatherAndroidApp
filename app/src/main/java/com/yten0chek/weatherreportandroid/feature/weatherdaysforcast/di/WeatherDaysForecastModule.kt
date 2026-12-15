package com.yten0chek.weatherreportandroid.feature.weatherdaysforcast.di

import androidx.lifecycle.ViewModel
import com.yten0chek.weatherreportandroid.core.presentation.ViewModelKey
import com.yten0chek.weatherreportandroid.feature.weatherdaysforcast.data.repository.WeatherDaysForecastRepositoryImpl
import com.yten0chek.weatherreportandroid.feature.weatherdaysforcast.domain.repository.WeatherDaysForecastRepository
import com.yten0chek.weatherreportandroid.feature.weatherdaysforcast.ui.WeatherDaysForecastViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.IntoMap


@Module
interface WeatherDaysForecastModule {
    @Binds
    fun bindWeatherDaysForecastRepository(
        impl: WeatherDaysForecastRepositoryImpl,
    ): WeatherDaysForecastRepository

    @Binds
    @IntoMap
    @ViewModelKey(WeatherDaysForecastViewModel::class)
    fun bindWeatherDaysForecastViewModel(
        impl : WeatherDaysForecastViewModel
    ) : ViewModel
}