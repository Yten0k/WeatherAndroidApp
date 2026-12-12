package com.yten0chek.weatherreportandroid.feature.citieslist.di

import androidx.lifecycle.ViewModel
import com.yten0chek.weatherreportandroid.core.presentation.ViewModelKey
import com.yten0chek.weatherreportandroid.feature.citieslist.ui.CitiesListViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.IntoMap

@Module
interface CitiesListModule {
    @Binds
    @IntoMap
    @ViewModelKey(CitiesListViewModel::class)
    fun bindGeocodingViewModel(impl: CitiesListViewModel) : ViewModel
}