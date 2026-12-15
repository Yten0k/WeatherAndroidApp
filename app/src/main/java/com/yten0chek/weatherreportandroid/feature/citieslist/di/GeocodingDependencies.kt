package com.yten0chek.weatherreportandroid.feature.citieslist.di

import com.yten0chek.weatherreportandroid.feature.citieslist.domain.repository.GeocodingRepository
import com.yten0chek.weatherreportandroid.feature.cityselection.domain.repository.CitySelectionRepository

interface GeocodingDependencies {

    val geocodingRepository : GeocodingRepository
    val citySelectionRepository : CitySelectionRepository
}