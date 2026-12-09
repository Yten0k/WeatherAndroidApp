package com.yten0chek.weatherreportandroid.app.di

import android.content.Context
import com.yten0chek.weatherreportandroid.core.di.NetworkModule
import com.yten0chek.weatherreportandroid.feature.cityselection.di.CitySelectionDependencies
import com.yten0chek.weatherreportandroid.feature.currentweather.di.WeatherExternalDependencies
import com.yten0chek.weatherreportandroid.feature.currentweather.di.WeatherModule
import com.yten0chek.weatherreportandroid.feature.currentweather.ui.HomeFragment
import com.yten0chek.weatherreportandroid.feature.settings.di.SettingsDataModule
import com.yten0chek.weatherreportandroid.feature.settings.di.SettingsExternalDependencies
import dagger.BindsInstance
import dagger.Component
import javax.inject.Singleton

@Component(
    modules = [
        WeatherModule::class,
        NetworkModule::class,
        SettingsDataModule::class,
    ]
)
interface AppComponent : SettingsExternalDependencies, WeatherExternalDependencies,
    CitySelectionDependencies {
    @Component.Factory
    interface Factory {
        fun create(
            @BindsInstance context: Context
        ): AppComponent
    }
}