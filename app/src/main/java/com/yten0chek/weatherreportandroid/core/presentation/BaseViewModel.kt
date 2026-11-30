package com.yten0chek.weatherreportandroid.core.presentation

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow

abstract class BaseViewModel<UiState : BaseUiState, OnAction : BaseUiAction, UiEffect : BaseUiEffect> :
    ViewModel() {
    protected abstract fun getInitialUiState(): UiState

    protected val mutableState = MutableStateFlow(getInitialUiState())
    protected val mutableUiEffect = MutableSharedFlow<UiEffect>(extraBufferCapacity = 1)

    val state = mutableState.asStateFlow()
    val uiEffect = mutableUiEffect.asSharedFlow()

    abstract fun onAction(action: OnAction)
}