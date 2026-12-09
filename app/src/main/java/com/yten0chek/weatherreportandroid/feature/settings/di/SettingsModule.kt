package com.yten0chek.weatherreportandroid.feature.settings.di

import androidx.lifecycle.ViewModel
import com.yten0chek.weatherreportandroid.core.presentation.ViewModelKey
import com.yten0chek.weatherreportandroid.feature.settings.ui.SettingsViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.IntoMap
@Module
interface SettingsModule {

    @Binds
    @IntoMap
    @ViewModelKey(SettingsViewModel::class)
    fun bindSettingsViewModel(
        impl : SettingsViewModel
    ) : ViewModel
}