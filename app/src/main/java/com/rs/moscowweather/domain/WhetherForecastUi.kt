package com.rs.moscowweather.domain

import com.rs.moscowweather.util.StringValue

data class WhetherForecastUi(
    // Title
    val city: String,
    val time: String,
    val date: String,

    // Today
    val description: String,
    val imgUrl: String,
    val temperature: String,
    val windMps: StringValue,
    val windDir: String,
    val feelsLikeC: String,

    // HoursForecast
    val hourItems: HourItems,

    // DayForecast
    val dayItems: DayItems
)

typealias HourItems = List<HourForecast>

data class HourForecast(
    val hour: String,
    val iconUrl: String,
    val temperature: String,
    )

typealias DayItems = List<DayForecast>

data class DayForecast(
    val date: String,
    val imgUrl: String,
    val isChanceOfRain: Boolean,
    val chanceRain: StringValue,
    val precip: StringValue,         // мм, осадки
    val tempMax: StringValue,
    val tempMin: StringValue,
    val humidity: StringValue,
    val wind: StringValue,
)