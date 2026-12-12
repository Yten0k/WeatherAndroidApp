package com.yten0chek.weatherreportandroid.feature.citieslist.di

import com.yten0chek.weatherreportandroid.feature.citieslist.data.remote.GeocodingApi
import dagger.Module
import dagger.Provides
import okhttp3.OkHttpClient
import retrofit2.Converter
import retrofit2.Retrofit

@Module
class GeocodingNetworkModule {
    @Provides
    @GeocodingRetrofit
    fun provideRetrofit(
        client: OkHttpClient,
        converterFactory: Converter.Factory,
    ): Retrofit =
        Retrofit.Builder()
            .baseUrl("https://geocoding-api.open-meteo.com/")
            .client(client)
            .addConverterFactory(converterFactory)
            .build()

    @Provides
    fun provideGeocodingApi(@GeocodingRetrofit retrofit: Retrofit): GeocodingApi =
        retrofit.create(GeocodingApi::class.java)
}