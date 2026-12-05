package com.yten0chek.weatherreportandroid.feature.currentweather.ui

import dagger.assisted.AssistedFactory

@AssistedFactory
interface HomeViewModelAssistedFactory {
    fun create(city : String) : HomeViewModelFactory
}