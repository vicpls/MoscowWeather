package com.rs.moscowweather.ui.main

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rs.data.ICoordinatsProvider
import com.rs.moscowweather.LOGTAG
import com.rs.moscowweather.R
import com.rs.moscowweather.domain.IWhetherUseCase
import com.rs.moscowweather.domain.WhetherForecastUi
import com.rs.moscowweather.util.StringValue
import com.rs.moscowweather.util.toStringValue
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.io.IOException
import javax.inject.Inject

private const val LOGTAG = "$LOGTAG.MainVM"

@HiltViewModel
class MainViewModel @Inject constructor(
    val whetherUC : IWhetherUseCase,
    val mskCoordProv: ICoordinatsProvider,
    ) : ViewModel() {

    val _mainVS : MutableStateFlow<UiState> = MutableStateFlow(UiState.Idle)
    val mainViewState = _mainVS.asStateFlow()


    fun forecastUpdate() {
        viewModelScope.launch {

            _mainVS.update { UiState.Loading }

            val nextState = try {
                val newFc = whetherUC.getWhetherForecastUseCase(mskCoordProv.mskCoordinat)
                UiState.Success(with(whetherUC){newFc.toMainViewState()})
            } catch (ioe: IOException) {
                Log.e(com.rs.moscowweather.ui.main.LOGTAG, "Can't update forecast", ioe)
                val msg = ioe.message?.toStringValue() ?: StringValue.ResId(R.string.unknow_err)
                UiState.Error(msg)
            }

            _mainVS.update { nextState }
        }
    }

    fun errShown(err: UiState.Error){
        _mainVS.update { UiState.Idle }
    }



}


sealed class UiState(){
    object Idle: UiState()
    object Loading: UiState()
    class Error(val desc: StringValue): UiState()
    class Success(val mainVS: WhetherForecastUi): UiState()
}

