package com.yten0chek.weatherreportandroid.core.presentation

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow

abstract class BaseViewModel<UiState : BaseUiState, OnAction : BaseUiAction> :
    ViewModel() {
    protected abstract fun getInitialUiState(): UiState

    protected val mutableState = MutableStateFlow(getInitialUiState())
    val state = mutableState.asStateFlow()
    abstract fun onAction(action: OnAction)
}