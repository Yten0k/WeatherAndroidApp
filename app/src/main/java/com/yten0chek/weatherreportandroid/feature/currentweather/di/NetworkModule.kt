package com.yten0chek.weatherreportandroid.feature.currentweather.di

import com.yten0chek.weatherreportandroid.core.network.retrofit
import com.yten0chek.weatherreportandroid.feature.currentweather.data.remote.WeatherApi
import dagger.Module
import dagger.Provides
import retrofit2.Retrofit

@Module
class NetworkModule {
    @Provides
    fun provideRetrofit() : Retrofit = retrofit

    @Provides
    fun provideWeatherApi(retrofit: Retrofit) : WeatherApi {
        return retrofit.create(WeatherApi::class.java)
    }
}