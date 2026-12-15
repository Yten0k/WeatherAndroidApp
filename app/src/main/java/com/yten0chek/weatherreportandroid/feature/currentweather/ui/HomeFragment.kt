package com.yten0chek.weatherreportandroid.feature.currentweather.ui

import android.content.Context
import android.os.Bundle
import com.yten0chek.weatherreportandroid.R
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.fragment.app.viewModels
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.yten0chek.weatherreportandroid.App
import com.yten0chek.weatherreportandroid.core.presentation.base.BaseFragment
import com.yten0chek.weatherreportandroid.feature.cityselection.ui.CitySelectionFragment
import com.yten0chek.weatherreportandroid.feature.currentweather.di.DaggerWeatherComponent
import com.yten0chek.weatherreportandroid.feature.settings.ui.SettingsFragment
import com.yten0chek.weatherreportandroid.feature.weatherdaysforcast.ui.WeatherDaysForecastFragment
import javax.inject.Inject

class HomeFragment : BaseFragment() {

    private val city: String
        get() = checkNotNull(requireArguments().getString("city"))

    private val latitude: Double
        get() {
            val args = requireArguments()
            require(args.containsKey("latitude")) { "Не передана широта" }
            return args.getDouble("latitude")
        }

    private val longitude: Double
        get() {
            val args = requireArguments()
            require(args.containsKey("longitude")) { "Не передана долгота" }
            return args.getDouble("longitude")
        }

    @Inject
    lateinit var homeViewModelFactory: HomeViewModelAssistedFactory

    override fun onAttach(context: Context) {
        super.onAttach(context)


        (requireActivity().application as App).appComponent?.let {
            checkNotNull(
                DaggerWeatherComponent.factory()
                    .create(it)
                    .inject(this)
            )
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.onAction(HomeUiAction.UiRefreshAction)
    }

    private val viewModel: HomeViewModel by viewModels {
        homeViewModelFactory.create(
            city = city,
            latitude = latitude,
            longitude = longitude
        )
    }

    @Composable
    override fun Content() {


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
                HomeUiEffect.OnForecast -> {
                    openForecast()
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
        parentFragmentManager.beginTransaction()
            .setReorderingAllowed(true)
            .replace(R.id.fragment_container, CitySelectionFragment())
            .addToBackStack(null)
            .commit()
    }

    private fun openSettings() {
        parentFragmentManager.beginTransaction()
            .setReorderingAllowed(true)
            .replace(R.id.fragment_container, SettingsFragment())
            .addToBackStack(null)
            .commit()
    }

    private fun openForecast(){

        val forecastFragment = WeatherDaysForecastFragment().apply {
            arguments = Bundle().apply {
                putString("city", city)
                putDouble("latitude", latitude)
                putDouble("longitude", longitude)
            }
        }

        parentFragmentManager.beginTransaction()
            .setReorderingAllowed(true)
            .replace(R.id.fragment_container, forecastFragment)
            .addToBackStack(null)
            .commit()
    }
}