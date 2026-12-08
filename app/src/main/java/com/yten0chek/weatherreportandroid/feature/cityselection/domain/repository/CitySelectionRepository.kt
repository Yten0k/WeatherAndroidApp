package com.yten0chek.weatherreportandroid.feature.cityselection.domain.repository

import com.yten0chek.weatherreportandroid.feature.cityselection.domain.model.City

interface CitySelectionRepository {
    suspend fun getDefault() : City?
}