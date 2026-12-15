package com.yten0chek.weatherreportandroid.feature.citieslist.di

import com.yten0chek.weatherreportandroid.feature.citieslist.ui.CitiesListFragment
import dagger.Component

@Component(
    modules = [CitiesListModule::class],
    dependencies = [GeocodingDependencies::class]
)
interface GeocodingComponent {
    fun inject(fragment: CitiesListFragment)

    @Component.Factory
    interface Factory{
        fun create(
            dependencies: GeocodingDependencies
        ) : GeocodingComponent
    }
}