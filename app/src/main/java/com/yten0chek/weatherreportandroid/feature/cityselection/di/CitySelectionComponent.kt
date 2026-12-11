package com.yten0chek.weatherreportandroid.feature.cityselection.di

import com.yten0chek.weatherreportandroid.MainActivity
import com.yten0chek.weatherreportandroid.feature.cityselection.domain.repository.CitySelectionRepository
import dagger.Component

@Component(
    modules = [CitySelectionModule::class],
    dependencies = [CitySelectionDependencies::class]
)
interface CitySelectionComponent {

    fun inject(activity: MainActivity)
    @Component.Factory
    interface Factory{
        fun create(
            dependencies: CitySelectionDependencies
        ) : CitySelectionComponent
    }
}