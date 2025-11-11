@file:Suppress("unused")

package com.rs.data

import com.rs.core.Condition
import com.rs.core.Current
import com.rs.core.Day
import com.rs.core.Forecast
import com.rs.core.ForecastDay
import com.rs.core.Hour
import com.rs.core.Location
import com.rs.core.WhetherForecast
import com.rs.data.source.WhetherDto




fun WhetherDto.toWhetherForecast(): WhetherForecast = WhetherForecast(
    location = Location(location.name),
    current = Current(
        lastUpdEpoch = current.lastUpdatedEpoch,
        lastUpdated = current.lastUpdated,
        tempC = current.tempC,
        condition = current.condition.toCondition(),
        windKph = current.windKph,
        windDir = current.windDir,
        precipMm = current.precipMm,
        humidity = current.humidity,
        feelslikeC = current.feelslikeC,
    ),
    forecast = Forecast(
        forecast.forecastday.map { it.toForecastDay() }
    )
)

fun WhetherDto.ConditionDto.toCondition() = Condition(
    text = text,
    icon = icon,
)

fun WhetherDto.ForecastDto.ForecastDayDto.toForecastDay() = ForecastDay(
    date = date,
    day = day.toDay(),
    hour = hour.map { it.toHour() },
)

fun WhetherDto.ForecastDto.ForecastDayDto.DayDto.toDay() = Day(
    maxtempC = maxtempC,
    mintempC = mintempC,
    maxwindKph = maxwindKph,
    totalprecipMm = totalprecipMm,
    avghumidity = avghumidity,
    dailyChanceOfRain = dailyChanceOfRain,
    condition = condition.toCondition(),
)

fun WhetherDto.ForecastDto.ForecastDayDto.HourDto.toHour() = Hour(
    timeEpoch = timeEpoch,
    time = time,
    tempC = tempC,
    condition = condition.toCondition(),
    windKph = windKph,
    windDir = windDir,
    precipMm = precipMm,
    humidity = humidity,
    feelslikeC = feelslikeC,
    chanceOfRain = chanceOfRain,
)