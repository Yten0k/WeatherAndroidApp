package com.yten0chek.weatherreportandroid.feature.currentweather.data.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.map

//val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "first_launch")
//
//fun counterFlow(): Flow<Int> =
//    context.dataStore.data.map { preferences -> preferens[EXAMPLE_COUNTER] ?: 0 }