package com.rs.moscowweather.ui.main

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.rs.moscowweather.ui.main.composable.MainScreen
import com.rs.moscowweather.ui.theme.MoscowWeatherTheme
import dagger.hilt.android.AndroidEntryPoint


val LocalSnackBarState = compositionLocalOf <MutableState<SnackbarHostState>> {
    throw IllegalStateException("SnackBar state did not define")
}

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            val snackBarHostState = remember { mutableStateOf(SnackbarHostState()) }

            MoscowWeatherTheme {
                CompositionLocalProvider(
                    LocalSnackBarState.provides(snackBarHostState)
                ) {
                    Scaffold(
                        snackbarHost = { SnackbarHost(
                            LocalSnackBarState.current.value,
                        ) },
                        modifier = Modifier.fillMaxSize()
                    ) { innerPadding ->
                        MainScreen(innerPadding)
                    }
                }
            }
        }
    }
}




