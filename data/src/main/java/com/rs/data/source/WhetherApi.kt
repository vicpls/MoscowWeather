package com.rs.data.source

import retrofit2.http.GET
import retrofit2.http.Query

interface WhetherApi {
    @GET("v1/forecast.json")
    suspend fun getWhetherFC(
        @Query("q") q: String,          // exp. "55.7569,37.6151"
        @Query("days") days: Int,
    ) : WhetherDto
}