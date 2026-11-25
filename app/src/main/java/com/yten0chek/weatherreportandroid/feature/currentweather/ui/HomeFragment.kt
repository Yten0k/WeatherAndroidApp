package com.yten0chek.weatherreportandroid.feature.currentweather.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import com.yten0chek.weatherreportandroid.WeatherApp
import com.yten0chek.weatherreportandroid.core.presentation.BaseFragment

class HomeFragment : BaseFragment() {

    @Composable
    override fun Content() {

        val application = requireActivity().application as WeatherApp
        val factory = application.container.homeViewModelFactory

        HomeScreenRoute(factory = factory, {})
    }
}