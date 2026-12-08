package com.yten0chek.weatherreportandroid.feature.cityselection.di

import com.yten0chek.weatherreportandroid.feature.cityselection.data.local.CitySelectLocalDataStore
import com.yten0chek.weatherreportandroid.feature.cityselection.data.local.LocalDataStoreCitySelect
import com.yten0chek.weatherreportandroid.feature.cityselection.data.repository.CitySelectionRepositoryImpl
import com.yten0chek.weatherreportandroid.feature.cityselection.domain.repository.CitySelectionRepository
import dagger.Binds
import dagger.Module

@Module
interface CitySelectionModule {

    @Binds
    fun bindCitySelectionRepository(impl : CitySelectionRepositoryImpl) : CitySelectionRepository

    @Binds
    fun bindCityLocalStore(impl : CitySelectLocalDataStore) : LocalDataStoreCitySelect
}