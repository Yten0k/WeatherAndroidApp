package com.yten0chek.weatherreportandroid.feature.home.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import com.yten0chek.weatherreportandroid.WeatherApp
import com.yten0chek.weatherreportandroid.app.di.AppContainer

class HomeFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val application = requireActivity().application as WeatherApp
        val factory = application.container.homeViewModelFactory

        return ComposeView(requireContext()).apply {
            setViewCompositionStrategy(
                ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed
            )
            setContent {
                HomeScreenRoute(factory = factory)
            }
        }

    }
}