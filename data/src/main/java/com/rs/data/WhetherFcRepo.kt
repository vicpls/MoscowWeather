package com.rs.data

import com.rs.core.WhetherForecast
import com.rs.data.source.INetworkDataSource
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext


interface IWhetherFcRepo {
    suspend fun updateWhetherFc(coordinates: String, days: Int = 3): WhetherForecast

}

class WhetherFcRepo(
    private val source: INetworkDataSource,
    private val dispatcher: CoroutineDispatcher
    ) : IWhetherFcRepo {

    override suspend fun updateWhetherFc(coordinates: String, days: Int): WhetherForecast {
        return withContext(dispatcher) {
            source.getWhetherFc(coordinates, days).toWhetherForecast()
        }
    }

}