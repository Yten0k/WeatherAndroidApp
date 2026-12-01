package com.yten0chek.weatherreportandroid.feature.currentweather.ui

import com.yten0chek.weatherreportandroid.R
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.yten0chek.weatherreportandroid.core.network.retrofit
import com.yten0chek.weatherreportandroid.core.presentation.BaseFragment
import com.yten0chek.weatherreportandroid.feature.currentweather.data.remote.WeatherApi
import com.yten0chek.weatherreportandroid.feature.currentweather.data.repository.WeatherRepositoryImpl
import com.yten0chek.weatherreportandroid.feature.currentweather.domain.repository.WeatherRepository
import com.yten0chek.weatherreportandroid.feature.settings.ui.SettingsFragment
import retrofit2.create

class HomeFragment : BaseFragment() {

    private val weatherRepository: WeatherRepository =
        WeatherRepositoryImpl(retrofit.create<WeatherApi>())
    private val homeViewModelFactory = HomeViewModelFactory(repository = weatherRepository)


    @Composable
    override fun Content() {

        val viewModel: HomeViewModel = viewModel(
            factory = homeViewModelFactory.homeViewModelFactory()
        )
        val state by viewModel.state.collectAsStateWithLifecycle()

        LaunchedEffect(state.effect) {
            when (state.effect) {
                HomeUiEffect.OnSettings -> {
                    openSettings()
                    viewModel.onAction(HomeUiAction.EffectHandled)
                }

                HomeUiEffect.OnCitySelect -> {
                    openCitySelection()
                    viewModel.onAction(HomeUiAction.EffectHandled)
                }
                null -> Unit
            }
        }

        HomeScreen(
            state = state,
            onAction = viewModel::onAction
        )
    }

    private fun openCitySelection() {

    }

    private fun openSettings() {
        parentFragmentManager.beginTransaction()
            .setReorderingAllowed(true)
            .replace(R.id.fragment_container, SettingsFragment())
            .addToBackStack(null)
            .commit()
    }
}