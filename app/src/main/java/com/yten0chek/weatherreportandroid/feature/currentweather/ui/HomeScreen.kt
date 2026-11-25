package com.yten0chek.weatherreportandroid.feature.currentweather.ui

import androidx.compose.ui.res.stringResource
import com.yten0chek.weatherreportandroid.R
import android.annotation.SuppressLint
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun HomeScreenRoute(factory: ViewModelProvider.Factory, onOpenCitiSelection : () -> Unit) {
    val viewModel: HomeViewModel = viewModel(factory = factory)
    val state by viewModel.state.collectAsStateWithLifecycle()
    HomeScreen(state, viewModel::onAction, onOpenCitiSelection)
}

@Composable
fun HomeScreen(
    state: HomeUiState,
    onAction: (HomeOnAction) -> Unit,
    onOpenCitiSelection : () -> Unit,
) {
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(state.error) {
        state.error?.let { snackbarHostState.showSnackbar(it) }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .background(Color.White)
    ) {
        Scaffold(
            topBar = {
                TopHomeBar(
                    state.city,
                    state.isLoading,
                    onOpenCitiSelection
                )
            },
            snackbarHost = { SnackbarHost(snackbarHostState) }
        ) { innerPadding ->

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .safeDrawingPadding()
                    .padding(innerPadding)
                    .background(Color.White)
            ) {

                MainContent(
                    temperature = state.temperature,
                    weatherSummary = state.weatherSummary,
                    windSpeed = state.windSpeed,
                    onAction = onAction,
                )

                Spacer(modifier = Modifier.weight(1f))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(onClick = {})
                        .padding(vertical = 12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(R.string.five_day_forecast),
                        fontSize = 22.sp,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            }
        }
    }

}

@Composable
fun TopHomeBar(
    city: String,
    isLoading: Boolean,
    onOpenCitiSelection : () -> Unit,
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(46.dp)
            .padding(horizontal = 8.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column() {
            Text(
                text = city,
                fontSize = 20.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f),
                color = MaterialTheme.colorScheme.onBackground
            )

            AnimatedVisibility(isLoading) {
                Text(text = stringResource(R.string.weather_loading), color = Color.Gray)
            }
        }

        Text(
            text = "+",
            fontSize = 24.sp,
            lineHeight = 36.sp,
            modifier = Modifier
                .clickable(onClick = { onOpenCitiSelection })
                .padding(horizontal = 6.dp),
            color = MaterialTheme.colorScheme.onBackground
        )

    }
}

@Composable
fun MainContent(
    temperature: String,
    weatherSummary: String,
    windSpeed: String,
    onAction: (HomeOnAction) -> Unit,
) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 28.dp)
    ) {
        Box(
            modifier = Modifier
                .height(170.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = temperature,
                fontSize = 150.sp,
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .clickable(onClick = { onAction(HomeOnAction.OnRefreshAction) })
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = weatherSummary,
            fontSize = 20.sp,
            lineHeight = 24.sp,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = windSpeed,
            fontSize = 20.sp,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}