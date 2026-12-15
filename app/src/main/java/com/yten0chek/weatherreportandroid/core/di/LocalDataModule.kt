package com.yten0chek.weatherreportandroid.core.di

import com.yten0chek.weatherreportandroid.core.data.local.CitiesLocalDataStore
import com.yten0chek.weatherreportandroid.core.data.local.LocalDataStore
import dagger.Binds
import dagger.Module

@Module
interface LocalDataModule {
    @Binds
    fun bindLocalDataStore(
        impl: CitiesLocalDataStore
    ): LocalDataStore
}