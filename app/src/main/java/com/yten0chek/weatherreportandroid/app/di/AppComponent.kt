package com.yten0chek.weatherreportandroid.app.di

import android.content.Context
import com.yten0chek.weatherreportandroid.core.di.NetworkModule
import com.yten0chek.weatherreportandroid.feature.citieslist.di.GeocodingDependencies
import com.yten0chek.weatherreportandroid.feature.citieslist.di.GeocodingModule
import com.yten0chek.weatherreportandroid.feature.citieslist.di.GeocodingNetworkModule
import com.yten0chek.weatherreportandroid.feature.cityselection.di.CitySelectionDependencies
import com.yten0chek.weatherreportandroid.feature.cityselection.di.CitySelectionModule
import com.yten0chek.weatherreportandroid.feature.currentweather.di.WeatherExternalDependencies
import com.yten0chek.weatherreportandroid.feature.currentweather.di.WeatherModule
import com.yten0chek.weatherreportandroid.feature.currentweather.di.WeatherNetworkModule
import com.yten0chek.weatherreportandroid.feature.settings.di.SettingsDataModule
import com.yten0chek.weatherreportandroid.feature.settings.di.SettingsExternalDependencies
import dagger.BindsInstance
import dagger.Component

@Component(
    modules = [
        WeatherModule::class,
        WeatherNetworkModule::class,
        GeocodingModule::class,
        GeocodingNetworkModule::class,
        NetworkModule::class,
        SettingsDataModule::class,
    ]
)
interface AppComponent : SettingsExternalDependencies, WeatherExternalDependencies,
    CitySelectionDependencies, GeocodingDependencies {
    @Component.Factory
    interface Factory {
        fun create(
            @BindsInstance context: Context
        ): AppComponent
    }
}