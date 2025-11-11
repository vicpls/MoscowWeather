package com.rs.core

class WhetherForecast (
    val location: Location,
    val current: Current,
    val forecast: Forecast
)

class Forecast(
    val forecastday: List<ForecastDay>
)

class ForecastDay(
    val date: String,           // 2025-11-05
    val day: Day,
    val hour: List<Hour>
)

class Day(
    val maxtempC: Float,
    val mintempC: Float,
    val maxwindKph: Float,
    val totalprecipMm: Float,
    val avghumidity: Int,
    val dailyChanceOfRain: Int,
    val condition: Condition,
)

class Hour(
    val timeEpoch: ULong,
    val time: String, // 2025-11-05 00:00
    val tempC: Float,
    val condition: Condition,
    val windKph: Float,
    val windDir: String,
    val precipMm: Float,
    val humidity: Int,
    val feelslikeC: Float,
    val chanceOfRain: Int,
)

class Location(
    val name: String
)

class Condition(
    val text: String,
    val icon: String,
)

class Current(
    val lastUpdEpoch: ULong,
    val lastUpdated: String,
    val tempC: Float,
    val condition: Condition,
    val windKph: Float,
    val windDir: String,
    val precipMm: Float,
    val humidity: Int,
    val feelslikeC: Float,
)