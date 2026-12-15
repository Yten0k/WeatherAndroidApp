package com.yten0chek.weatherreportandroid.feature.citieslist.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.yten0chek.weatherreportandroid.R
import com.yten0chek.weatherreportandroid.feature.citieslist.domain.model.FavoriteCityList


@Composable
fun CitiesListScreen(
    state: CitiesListUiState,
    onAction: (CitiesListUiAction)-> Unit
){
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(state.error) {
        state.error?.let { snackbarHostState.showSnackbar(it) }
        onAction(CitiesListUiAction.SnackBarHandled)
    }

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding(),
        topBar = {
            CitiesListTopBar(
                input = state.input,
                onInputChange = {
                    onAction(CitiesListUiAction.UiInputAction(it))
                },
                onBack = {
                    onAction(CitiesListUiAction.UiBackAction)
                },
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { innerPadding ->
        CitiesListContent(
            cityNames = state.citiesList.orEmpty(),
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            onAction = onAction
        )
    }
}

@Composable
private fun CitiesListTopBar(
    input: String,
    onInputChange: (String) -> Unit,
    onBack: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        OutlinedTextField(
            value = input,
            onValueChange = onInputChange,
            modifier = Modifier.weight(1f),
            placeholder = { Text(stringResource(R.string.type_text)) },
            singleLine = true,
        )

        TextButton(onClick = onBack) {
            Text(stringResource(R.string.on_back))
        }
    }
}

@Composable
private fun CitiesListContent(
    cityNames: List<FavoriteCityList>,
    modifier: Modifier = Modifier,
    onAction: (CitiesListUiAction) -> Unit,
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(
            horizontal = 16.dp,
            vertical = 8.dp,
        ),
    ) {
        items(cityNames) { city ->
            CityRow(id = city.id, name = city.displayName, onAction = onAction)
        }
    }
}

@Composable
private fun CityRow(id : Long, name: String, onAction: (CitiesListUiAction) -> Unit) {
    Text(
        text = name,
        style = MaterialTheme.typography.bodyLarge,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp)
            .clickable(onClick = { onAction(CitiesListUiAction.UiAddFavorite(id)) })
    )
}