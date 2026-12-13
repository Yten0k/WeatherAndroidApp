package com.yten0chek.weatherreportandroid.feature.cityselection.di

import androidx.lifecycle.ViewModel
import com.yten0chek.weatherreportandroid.core.data.local.CitiesLocalDataStore
import com.yten0chek.weatherreportandroid.core.data.local.LocalDataStore
import com.yten0chek.weatherreportandroid.core.presentation.ViewModelKey
import com.yten0chek.weatherreportandroid.feature.cityselection.data.repository.CitySelectionRepositoryImpl
import com.yten0chek.weatherreportandroid.feature.cityselection.domain.repository.CitySelectionRepository
import com.yten0chek.weatherreportandroid.feature.cityselection.ui.CitySelectionViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.IntoMap

@Module
interface CitySelectionModule {

    @Binds
    fun bindCitySelectionRepository(impl : CitySelectionRepositoryImpl) : CitySelectionRepository

    @Binds
    fun bindCityLocalStore(impl : CitiesLocalDataStore) : LocalDataStore

    @Binds
    @IntoMap
    @ViewModelKey(CitySelectionViewModel::class)
    fun bindCitySelectionViewModel(impl : CitySelectionViewModel) : ViewModel
}