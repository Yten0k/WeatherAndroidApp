package com.yten0chek.weatherreportandroid.feature.cityselection.di

import com.yten0chek.weatherreportandroid.MainActivity
import com.yten0chek.weatherreportandroid.feature.cityselection.domain.repository.CitySelectionRepository
import com.yten0chek.weatherreportandroid.feature.cityselection.ui.CitySelectionFragment
import dagger.Component

@Component(
    modules = [CitySelectionModule::class],
    dependencies = [CitySelectionDependencies::class]
)
interface CitySelectionComponent {

    fun inject(activity: MainActivity)
    fun inject(fragment: CitySelectionFragment)
    @Component.Factory
    interface Factory{
        fun create(
            dependencies: CitySelectionDependencies
        ) : CitySelectionComponent
    }
}