package com.yten0chek.weatherreportandroid.feature.settings.di

import androidx.lifecycle.ViewModel
import com.yten0chek.weatherreportandroid.core.presentation.ViewModelKey
import com.yten0chek.weatherreportandroid.feature.settings.data.local.LocalDataStore
import com.yten0chek.weatherreportandroid.feature.settings.data.local.SettingsLocalDataStore
import com.yten0chek.weatherreportandroid.feature.settings.data.repository.SettingsRepositoryImpl
import com.yten0chek.weatherreportandroid.feature.settings.domain.repository.SettingsRepository
import com.yten0chek.weatherreportandroid.feature.settings.ui.SettingsViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.ClassKey
import dagger.multibindings.IntoMap
import javax.inject.Singleton

@Module
interface SettingsModule {

    @Binds
    fun bindSettingsRepository(
        impl : SettingsRepositoryImpl
    ) : SettingsRepository

    @Binds
    @SettingsScope
    fun bindLocalStore(
        impl : SettingsLocalDataStore
    ) : LocalDataStore

    @Binds
    @IntoMap
    @ViewModelKey(SettingsViewModel::class)
    fun bindSettingsViewModel(
        impl : SettingsViewModel
    ) : ViewModel
}