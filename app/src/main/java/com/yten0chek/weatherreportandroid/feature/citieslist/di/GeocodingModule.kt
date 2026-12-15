package com.yten0chek.weatherreportandroid.feature.citieslist.di

import com.yten0chek.weatherreportandroid.feature.citieslist.data.repository.GeocodingRepositoryImpl
import com.yten0chek.weatherreportandroid.feature.citieslist.domain.repository.GeocodingRepository
import dagger.Binds
import dagger.Module

@Module
interface GeocodingModule {

    @Binds
    fun bindGeocodingRepository(impl: GeocodingRepositoryImpl): GeocodingRepository
}