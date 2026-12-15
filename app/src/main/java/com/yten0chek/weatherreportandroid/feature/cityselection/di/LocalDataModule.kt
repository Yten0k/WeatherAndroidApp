package com.yten0chek.weatherreportandroid.feature.cityselection.di

import com.yten0chek.weatherreportandroid.feature.cityselection.data.local.CitiesLocalDataStore
import com.yten0chek.weatherreportandroid.feature.cityselection.data.local.LocalDataStore
import dagger.Binds
import dagger.Module

@Module
interface LocalDataModule {
    @Binds
    fun bindLocalDataStore(
        impl: CitiesLocalDataStore
    ): LocalDataStore
}