package com.yten0chek.weatherreportandroid.feature.citieslist.di

import androidx.lifecycle.ViewModel
import com.yten0chek.weatherreportandroid.core.data.local.CitiesLocalDataStore
import com.yten0chek.weatherreportandroid.core.data.local.LocalDataStore
import com.yten0chek.weatherreportandroid.core.presentation.ViewModelKey
import com.yten0chek.weatherreportandroid.feature.citieslist.data.repository.GeocodingRepositoryImpl
import com.yten0chek.weatherreportandroid.feature.citieslist.domain.repository.GeocodingRepository
import com.yten0chek.weatherreportandroid.feature.citieslist.ui.CitiesListViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.IntoMap

@Module
interface GeocodingModule {

    @Binds
    fun bindGeocodingRepository(impl: GeocodingRepositoryImpl): GeocodingRepository

    @Binds
    fun bindLocalDataStore(impl : CitiesLocalDataStore) : LocalDataStore
}