package com.yten0chek.weatherreportandroid.feature.settings.di

import com.yten0chek.weatherreportandroid.feature.settings.data.local.LocalDataStoreSettings
import com.yten0chek.weatherreportandroid.feature.settings.data.local.SettingsLocalDataStore
import com.yten0chek.weatherreportandroid.feature.settings.data.repository.SettingsRepositoryImpl
import com.yten0chek.weatherreportandroid.feature.settings.domain.repository.SettingsRepository
import dagger.Binds
import dagger.Module

@Module
interface SettingsDataModule {
    @Binds
    fun bindSettingsRepository(
        impl : SettingsRepositoryImpl
    ) : SettingsRepository

    @Binds
    fun bindLocalStore(
        impl : SettingsLocalDataStore
    ) : LocalDataStoreSettings
}