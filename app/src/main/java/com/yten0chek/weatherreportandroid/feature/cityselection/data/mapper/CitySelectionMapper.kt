package com.yten0chek.weatherreportandroid.feature.cityselection.data.mapper

import com.yten0chek.weatherreportandroid.feature.cityselection.data.dto.FavoriteCityDto
import com.yten0chek.weatherreportandroid.feature.cityselection.domain.model.FavoriteCity

fun FavoriteCityDto.toDomain(isDefault : Boolean): FavoriteCity {
    return FavoriteCity(
        id = id,
        name = name,
        isDefault = isDefault,
        latitude = latitude,
        longitude = longitude
    )
}