package com.yten0chek.weatherreportandroid.feature.weatherdaysforcast.ui

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.fragment.app.viewModels
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.yten0chek.weatherreportandroid.App
import com.yten0chek.weatherreportandroid.R
import com.yten0chek.weatherreportandroid.core.presentation.base.BaseFragment
import com.yten0chek.weatherreportandroid.feature.currentweather.di.DaggerWeatherComponent
import com.yten0chek.weatherreportandroid.feature.settings.ui.SettingsFragment
import com.yten0chek.weatherreportandroid.feature.weatherdaysforcast.di.DaggerWeatherDaysForecastComponent
import javax.inject.Inject
import kotlin.getValue

class WeatherDaysForecastFragment : BaseFragment() {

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
    lateinit var weatherDaysForecastViewModelFactory: WeatherDaysForecastViewModelAssistedFactory

    override fun onAttach(context: Context) {
        super.onAttach(context)


        (requireActivity().application as App).appComponent?.let {
            checkNotNull(
                DaggerWeatherDaysForecastComponent.factory()
                    .create(it)
                    .inject(this)
            )
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.onAction(WeatherDaysForecastUiAction.UiRefreshAction)
    }

    private val viewModel: WeatherDaysForecastViewModel by viewModels {
        weatherDaysForecastViewModelFactory.create(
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
                WeatherDaysForecastUiEffect.OnBack -> {
                    onBack()
                    viewModel.onAction(WeatherDaysForecastUiAction.EffectHandled)
                }

                WeatherDaysForecastUiEffect.OnSettings -> {
                    openSetting()
                    viewModel.onAction(WeatherDaysForecastUiAction.EffectHandled)
                }
                null -> Unit
            }
        }
        WeatherDaysForecastScreen(
            state = state,
            onAction = viewModel::onAction
        )
    }

    private fun openSetting() {
        parentFragmentManager.beginTransaction()
            .setReorderingAllowed(true)
            .replace(R.id.fragment_container, SettingsFragment())
            .addToBackStack(null)
            .commit()
    }

    private fun onBack() {
        parentFragmentManager.popBackStack()
    }
}