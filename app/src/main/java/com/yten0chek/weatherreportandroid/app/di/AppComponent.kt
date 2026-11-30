package com.yten0chek.weatherreportandroid.app.di

import com.yten0chek.weatherreportandroid.feature.currentweather.di.NetworkModule
import com.yten0chek.weatherreportandroid.feature.currentweather.di.WeatherModule
import com.yten0chek.weatherreportandroid.feature.currentweather.ui.HomeFragment
import dagger.Component

@Component(
    modules = [
        WeatherModule::class,
        NetworkModule::class
    ]
)
interface AppComponent{
    fun inject(fragment: HomeFragment)
}