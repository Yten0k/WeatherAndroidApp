package com.yten0chek.weatherreportandroid.feature.cityselection.ui

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.yten0chek.weatherreportandroid.R


@Composable
fun CitySelectionScreen(
    state: CitySelectionUiState,
    onAction: (CitySelectionUiAction) -> Unit,
) {
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(state.snackbarError) {
        state.snackbarError?.let { snackbarHostState.showSnackbar(it) }
        onAction(CitySelectionUiAction.SnackBarHandled)
    }

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding(),
        topBar = {
            TopSelectBar(onAction = onAction)
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { innerPadding ->
        CitySelectionGrid(
            cities = state.cities,
            onAction = onAction,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
        )
    }
}

@Composable
private fun TopSelectBar(
    onAction: (CitySelectionUiAction) -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(46.dp)
            .padding(horizontal = 8.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = stringResource(R.string.city_selection_title),
            fontSize = 22.sp,
            modifier = Modifier.weight(1f),
            color = MaterialTheme.colorScheme.onBackground
        )

        Row() {
            Text(
                text = stringResource(R.string.settings),
                fontSize = 24.sp,
                lineHeight = 36.sp,
                modifier = Modifier
                    .clickable(onClick = { onAction(CitySelectionUiAction.UiSettings) })
                    .padding(horizontal = 6.dp),
                color = MaterialTheme.colorScheme.onBackground
            )
        }
    }
}

@Composable
private fun CitySelectionGrid(
    cities: List<CityCardState>,
    onAction: (CitySelectionUiAction) -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        items(cities, key = { it.id }) { city ->
            CityCard(
                name = city.name,
                temperature = city.temperature,
                weather = city.weather,
                isDefault = city.isDefault,
                isLoading = city.isLoading,
                error = city.error,
                onAction = onAction,
                id = city.id
            )
        }

        item(key = "add_city") {
            AddCityCard(onClick = { onAction(CitySelectionUiAction.UiCityList) })
        }
    }
}

@Composable
private fun CityCard(
    name: String,
    temperature: String,
    weather: String,
    isDefault: Boolean,
    isLoading: Boolean,
    error: String?,
    id: Long,
    onAction: (CitySelectionUiAction) -> Unit
) {

    val background by animateColorAsState(
        targetValue = if (isDefault) {
            MaterialTheme.colorScheme.secondaryContainer
        } else {
            MaterialTheme.colorScheme.surfaceVariant
        },
        animationSpec = tween(durationMillis = 400),
    )


    Card(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1f)
            .combinedClickable(
                onClick = { onAction(CitySelectionUiAction.UiCitySelect(id)) },
                onLongClick = { onAction(CitySelectionUiAction.UiSetDefault(id)) }
            ),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = background),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
        ) {
            BasicText(
                text = name,
                modifier = Modifier.fillMaxWidth(),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                autoSize = TextAutoSize.StepBased(
                    minFontSize = 14.sp,
                    maxFontSize = 22.sp,
                    stepSize = 1.sp,
                ),
            )

            Spacer(modifier = Modifier.weight(1f))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Bottom,
            ) {
                Box(modifier = Modifier.weight(1f)) {
                    CityWeatherContent(
                        temperature = temperature,
                        weather = weather,
                        isLoading = isLoading,
                        error = error,
                        id = id,
                        onAction = onAction,
                    )
                }

                IconButton(
                    onClick = { onAction(CitySelectionUiAction.UiCityDelete(id)) },
                ) {
                    Text("×", fontSize = 28.sp)
                }
            }
        }
    }
}

@Composable
private fun CityWeatherContent(
    temperature: String,
    weather: String,
    isLoading: Boolean,
    error: String?,
    id: Long,
    onAction: (CitySelectionUiAction) -> Unit,
) {
    when {
        isLoading -> {
            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }

        error != null -> {
            Column {
                Text(
                    text = error,
                    color = MaterialTheme.colorScheme.error,
                    fontSize = 12.sp

                )
                Text(
                    text = stringResource(R.string.retry),
                    fontSize = 12.sp,
                    modifier = Modifier
                        .padding(top = 8.dp)
                        .clickable(onClick = {onAction(CitySelectionUiAction.UiRefresh(id)) })

                )
            }
        }

        else -> {
            Column(
                modifier = Modifier.fillMaxWidth().padding(top = 10.dp),
            ) {
                Text(
                    text = temperature,
                    fontSize = 40.sp
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = weather,
                    modifier = Modifier.weight(1f),
                    fontSize = 33.sp
                )
            }
        }
    }
}

@Composable
private fun AddCityCard(onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1f),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
        ),
    ) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text(stringResource(R.string.plus), fontSize = 48.sp)
        }
    }
}
