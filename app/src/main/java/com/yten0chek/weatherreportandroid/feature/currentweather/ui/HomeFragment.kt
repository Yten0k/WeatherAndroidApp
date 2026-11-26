package com.yten0chek.weatherreportandroid.feature.currentweather.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.yten0chek.weatherreportandroid.core.network.retrofit
import com.yten0chek.weatherreportandroid.core.presentation.BaseFragment
import com.yten0chek.weatherreportandroid.feature.currentweather.data.remote.WeatherApi
import com.yten0chek.weatherreportandroid.feature.currentweather.data.repository.WeatherRepositoryImpl
import com.yten0chek.weatherreportandroid.feature.currentweather.domain.repository.WeatherRepository
import retrofit2.create

class HomeFragment : BaseFragment() {

    private val weatherRepository: WeatherRepository =
        WeatherRepositoryImpl(retrofit.create<WeatherApi>())
    private val homeViewModelFactory: ViewModelProvider.Factory =
        homeViewModelFactory(repository = weatherRepository, { openCitySelection() })

    @Composable
    override fun Content() {

        val viewModel: HomeViewModel = viewModel(factory = homeViewModelFactory)
        val state by viewModel.state.collectAsStateWithLifecycle()

        HomeScreen(
            state=state,
            onAction =viewModel::onAction
        )
    }

    private fun openCitySelection(){

    }
}