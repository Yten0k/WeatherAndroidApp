package com.yten0chek.weatherreportandroid.feature.currentweather.di


import com.yten0chek.weatherreportandroid.feature.currentweather.data.repository.WeatherRepositoryImpl
import com.yten0chek.weatherreportandroid.feature.currentweather.domain.repository.WeatherRepository
import dagger.Binds
import dagger.Module
import dagger.Reusable

@Module
interface WeatherModule {

    @Reusable
    @Binds
    fun bindWeatherRepository(impl: WeatherRepositoryImpl): WeatherRepository

}