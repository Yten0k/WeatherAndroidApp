package com.yten0chek.weatherreportandroid.app.di

import android.content.Context
import com.yten0chek.weatherreportandroid.feature.cityselection.di.LocalDataModule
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
import com.yten0chek.weatherreportandroid.feature.weatherdaysforcast.di.WeatherDaysForecastDependencies
import com.yten0chek.weatherreportandroid.feature.weatherdaysforcast.di.WeatherDaysForecastModule
import com.yten0chek.weatherreportandroid.feature.weatherdaysforcast.ui.WeatherDaysForecastViewModel
import dagger.BindsInstance
import dagger.Component
import javax.inject.Singleton

@Singleton
@Component(
    modules = [
        WeatherModule::class,
        WeatherNetworkModule::class,
        GeocodingModule::class,
        GeocodingNetworkModule::class,
        NetworkModule::class,
        LocalDataModule::class,
        CitySelectionModule::class,
        WeatherDaysForecastModule::class,
        SettingsDataModule::class,
    ]
)
interface AppComponent : SettingsExternalDependencies, WeatherExternalDependencies,
    CitySelectionDependencies, GeocodingDependencies, WeatherDaysForecastDependencies {
    @Component.Factory
    interface Factory {
        fun create(
            @BindsInstance context: Context
        ): AppComponent
    }
}