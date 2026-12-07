package com.yten0chek.weatherreportandroid.feature.currentweather.di


import androidx.lifecycle.ViewModel
import com.yten0chek.weatherreportandroid.core.presentation.ViewModelKey
import com.yten0chek.weatherreportandroid.feature.currentweather.data.repository.WeatherRepositoryImpl
import com.yten0chek.weatherreportandroid.feature.currentweather.domain.repository.WeatherRepository
import com.yten0chek.weatherreportandroid.feature.currentweather.ui.HomeViewModel
import dagger.Binds
import dagger.Module
import dagger.Reusable
import dagger.multibindings.IntoMap

@Module
interface WeatherModule {

    @Reusable
    @Binds
    fun bindWeatherRepository(impl: WeatherRepositoryImpl): WeatherRepository

    @Binds
    @IntoMap
    @ViewModelKey(HomeViewModel::class)
    fun bindWeatherViewModel(
        impl: HomeViewModel
    ): ViewModel
}