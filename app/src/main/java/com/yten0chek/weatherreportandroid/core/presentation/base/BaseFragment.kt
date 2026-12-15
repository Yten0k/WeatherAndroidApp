package com.yten0chek.weatherreportandroid.core.presentation.base

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.ComposeView
import androidx.fragment.app.Fragment


abstract class BaseFragment : Fragment() {
    private val rootView: ComposeView
        get() = view as ComposeView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View = ComposeView(requireContext())

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setViewContent()
    }

    @Composable
    abstract fun Content()

    private fun setViewContent() {
        rootView.setContent {
            Content()
        }
    }
}