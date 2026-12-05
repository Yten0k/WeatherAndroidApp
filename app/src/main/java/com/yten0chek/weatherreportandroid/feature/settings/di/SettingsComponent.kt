package com.yten0chek.weatherreportandroid.feature.settings.di

import android.content.Context
import com.yten0chek.weatherreportandroid.feature.settings.ui.SettingsFragment
import dagger.BindsInstance
import dagger.Component

@Component(
    modules = [SettingsModule::class],
    dependencies = [SettingsExternalDependencies::class]
)
interface SettingsComponent {

    fun inject(fragment: SettingsFragment)

    @Component.Factory
    interface Factory{
        fun create(
            dependencies: SettingsExternalDependencies
        ) : SettingsComponent
    }
}