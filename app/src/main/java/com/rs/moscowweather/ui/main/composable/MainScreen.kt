package com.rs.moscowweather.ui.main.composable

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.rs.moscowweather.domain.WhetherForecastUi
import com.rs.moscowweather.ui.main.MainViewModel
import com.rs.moscowweather.ui.main.UiState


@Composable
fun MainScreen(
    innerPadding: PaddingValues,
    viewModel: MainViewModel = hiltViewModel()
) {
    val uiState by viewModel.mainViewState.collectAsStateWithLifecycle()


    LaunchedEffect(null) {
        if (uiState is UiState.Idle) viewModel.forecastUpdate()
    }

    PullToRefreshBox(
        isRefreshing = uiState is UiState.Loading,
        onRefresh = viewModel::forecastUpdate
    ) {
        val colMod = if (uiState is UiState.Idle
            || uiState is UiState.Error) {
            Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
        } else {
            Modifier.padding(innerPadding)
        }

        Column(modifier = colMod) {
            when (uiState) {
                is UiState.Loading -> {
                    TitleSkeleton()
                }

                is UiState.Error -> {
                    TitleSkeleton()

                    val mes = uiState as UiState.Error
                    WhAlertDialog(
                        mes.desc,
                        viewModel::forecastUpdate
                    ) { viewModel.errShown(mes) }
                }

                UiState.Idle -> {
                    TitleSkeletonStatic()
                }

                is UiState.Success -> {
                    val sState = (uiState as UiState.Success).mainVS
                    SuccessScreen(sState)
                }
            }
        }
    }
}

@Composable
fun SuccessScreen(state: WhetherForecastUi){

    LazyColumn {
        with(state) {
            item { Title(city, time, date)}

            item {TodayWhether(description, imgUrl, temperature, feelsLikeC, windMps.asString(), windDir)
            Spacer(Modifier.height(6.dp))}

            item {HoursForecast(hourItems)
            Spacer(Modifier.height(8.dp))}

            itemsIndexed(dayItems) { index, item ->
                DayForecast(item)
                if (index < dayItems.size-1) HorizontalDivider(Modifier.padding(12.dp))
            }

        }
    }
}



