package com.yten0chek.weatherreportandroid.feature.currentweather.di

import com.yten0chek.weatherreportandroid.feature.currentweather.ui.HomeFragment
import com.yten0chek.weatherreportandroid.feature.settings.di.SettingsModule
import dagger.Component

@Component(
    modules = [SettingsModule::class],
    dependencies = [WeatherExternalDependencies::class]
)
interface WeatherComponent {
    fun inject(fragment: HomeFragment)

    @Component.Factory
    interface Factory{
        fun create(
            dependencies: WeatherExternalDependencies
        ) : WeatherComponent
    }
}