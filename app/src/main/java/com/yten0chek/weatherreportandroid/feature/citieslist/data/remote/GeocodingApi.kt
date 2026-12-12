package com.yten0chek.weatherreportandroid.feature.citieslist.data.remote

import com.yten0chek.weatherreportandroid.feature.citieslist.data.remote.dto.GeocodingResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface GeocodingApi {
    @GET("v1/search?language=ru")
    suspend fun search(
        @Query("name") name: String,
    ): GeocodingResponseDto
}