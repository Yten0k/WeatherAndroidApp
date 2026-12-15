package com.yten0chek.weatherreportandroid.feature.weatherdaysforcast.di

import com.yten0chek.weatherreportandroid.feature.weatherdaysforcast.ui.WeatherDaysForecastFragment
import dagger.Component

@Component(dependencies = [WeatherDaysForecastDependencies::class])
interface WeatherDaysForecastComponent {
    fun inject(fragment: WeatherDaysForecastFragment)

    @Component.Factory
    interface Factory {
        fun create(dependencies: WeatherDaysForecastDependencies): WeatherDaysForecastComponent
    }
}