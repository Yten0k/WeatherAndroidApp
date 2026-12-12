package com.yten0chek.weatherreportandroid.feature.cityselection.di

import com.yten0chek.weatherreportandroid.core.data.local.CitiesLocalDataStore
import com.yten0chek.weatherreportandroid.core.data.local.LocalDataStore
import com.yten0chek.weatherreportandroid.feature.cityselection.data.repository.CitySelectionRepositoryImpl
import com.yten0chek.weatherreportandroid.feature.cityselection.domain.repository.CitySelectionRepository
import dagger.Binds
import dagger.Module

@Module
interface CitySelectionModule {

    @Binds
    fun bindCitySelectionRepository(impl : CitySelectionRepositoryImpl) : CitySelectionRepository

    @Binds
    fun bindCityLocalStore(impl : CitiesLocalDataStore) : LocalDataStore
}