package com.yten0chek.weatherreportandroid.feature.cityselection.data.repository

import com.yten0chek.weatherreportandroid.feature.cityselection.data.local.LocalDataStoreCitySelect
import com.yten0chek.weatherreportandroid.feature.cityselection.data.mapper.toDomain
import com.yten0chek.weatherreportandroid.feature.cityselection.domain.model.City
import com.yten0chek.weatherreportandroid.feature.cityselection.domain.repository.CitySelectionRepository
import javax.inject.Inject

class CitySelectionRepositoryImpl @Inject constructor(
    private val localDataStore: LocalDataStoreCitySelect
) : CitySelectionRepository {
    override suspend fun getDefault(): City? {
        return localDataStore.getDefault().toDomain()
    }
}