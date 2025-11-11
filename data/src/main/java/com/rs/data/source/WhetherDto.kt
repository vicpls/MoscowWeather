package com.rs.data.source


import androidx.annotation.Keep
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Suppress("unused")
@Keep
@Serializable
class WhetherDto(
    val location: LocationDto,
    val current: CurrentDto,
    val forecast: ForecastDto
) {
    @Keep
    @Serializable
    class LocationDto(
        val name: String, // Москва
        val region: String, // Moscow City
        val country: String, // Russia
        val lat: String, // 55.752
        val lon: String, // 37.616
        @SerialName("tz_id")
        val tzId: String, // Europe/Moscow
        @SerialName("localtime_epoch")
        val localtimeEpoch: ULong, // 1762332425
        val localtime: String // 2025-11-05 11:47
    )

    @Keep
    @Serializable
    class ConditionDto(
        val text: String, // Partly cloudy
        val icon: String, // //cdn.weatherapi.com/weather/64x64/day/116.png
        val code: Int // 1003
    )

    @Keep
    @Serializable
    class CurrentDto(
        @SerialName("last_updated_epoch")
        val lastUpdatedEpoch: ULong, // 1762332300
        @SerialName("last_updated")
        val lastUpdated: String, // 2025-11-05 11:45
        @SerialName("temp_c")
        val tempC: Float, // 7.1
        @SerialName("temp_f")
        val tempF: Float, // 44.8
        @SerialName("is_day")
        val isDay: Int, // 1
        val condition: ConditionDto,
        @SerialName("wind_mph")
        val windMph: Float, // 8.3
        @SerialName("wind_kph")
        val windKph: Float, // 13.3
        @SerialName("wind_degree")
        val windDegree: Int, // 226
        @SerialName("wind_dir")
        val windDir: String, // SW
        @SerialName("pressure_mb")
        val pressureMb: Float, // 1027
        @SerialName("pressure_in")
        val pressureIn: Float, // 30.33
        @SerialName("precip_mm")
        val precipMm: Float, // 0
        @SerialName("precip_in")
        val precipIn: Float, // 0
        val humidity: Int, // 87
        val cloud: Int, // 75
        @SerialName("feelslike_c")
        val feelslikeC: Float, // 4.6
        @SerialName("feelslike_f")
        val feelslikeF: Float, // 40.3
        @SerialName("windchill_c")
        val windchillC: Float, // 5.4
        @SerialName("windchill_f")
        val windchillF: Float, // 41.8
        @SerialName("heatindex_c")
        val heatindexC: Float, // 7.8
        @SerialName("heatindex_f")
        val heatindexF: Float, // 46
        @SerialName("dewpoint_c")
        val dewpointC: Float, // 2.7
        @SerialName("dewpoint_f")
        val dewpointF: Float, // 36.9
        @SerialName("vis_km")
        val visKm: Float, // 10
        @SerialName("vis_miles")
        val visMiles: Float, // 6
        val uv: Float, // 0.6
        @SerialName("gust_mph")
        val gustMph: Float, // 11.1
        @SerialName("gust_kph")
        val gustKph: Float // 17.9
    )

    @Keep
    @Serializable
    class ForecastDto(
        val forecastday: List<ForecastDayDto>
    ) {
        @Keep
        @Serializable
        class ForecastDayDto(
            val date: String, // 2025-11-05
            @SerialName("date_epoch")
            val dateEpoch: ULong, // 1762300800
            val day: DayDto,
            val astro: AstroDto,
            val hour: List<HourDto>
        ) {
            @Keep
            @Serializable
            class DayDto(
                @SerialName("maxtemp_c")
                val maxtempC: Float, // 8.8
                @SerialName("maxtemp_f")
                val maxtempF: Float, // 47.8
                @SerialName("mintemp_c")
                val mintempC: Float, // 4.4
                @SerialName("mintemp_f")
                val mintempF: Float, // 39.9
                @SerialName("avgtemp_c")
                val avgtempC: Float, // 6.8
                @SerialName("avgtemp_f")
                val avgtempF: Float, // 44.2
                @SerialName("maxwind_mph")
                val maxwindMph: Float, // 10.1
                @SerialName("maxwind_kph")
                val maxwindKph: Float, // 16.2
                @SerialName("totalprecip_mm")
                val totalprecipMm: Float, // 0.97
                @SerialName("totalprecip_in")
                val totalprecipIn: Float, // 0.04
                @SerialName("totalsnow_cm")
                val totalsnowCm: Float, // 0
                @SerialName("avgvis_km")
                val avgvisKm: Float, // 9.3
                @SerialName("avgvis_miles")
                val avgvisMiles: Float, // 6
                val avghumidity: Int, // 78
                @SerialName("daily_will_it_rain")
                val dailyWillItRain: Int, // 0
                @SerialName("daily_chance_of_rain")
                val dailyChanceOfRain: Int, // 0
                @SerialName("daily_will_it_snow")
                val dailyWillItSnow: Int, // 0
                @SerialName("daily_chance_of_snow")
                val dailyChanceOfSnow: Int, // 0
                val condition: ConditionDto,
                val uv: Float // 0.1
            )

            @Keep
            @Serializable
            class AstroDto(
                val sunrise: String, // 07:45 AM
                val sunset: String, // 04:41 PM
                val moonrise: String, // 04:00 PM
                val moonset: String, // 07:40 AM
                @SerialName("moon_phase")
                val moonPhase: String, // Full Moon
                @SerialName("moon_illumination")
                val moonIllumination: Int, // 99
                @SerialName("is_moon_up")
                val isMoonUp: Int, // 1
                @SerialName("is_sun_up")
                val isSunUp: Int // 0
            )

            @Keep
            @Serializable
            class HourDto(
                @SerialName("time_epoch")
                val timeEpoch: ULong, // 1762290000
                val time: String, // 2025-11-05 00:00
                @SerialName("temp_c")
                val tempC: Float, // 6.1
                @SerialName("temp_f")
                val tempF: Float, // 42.7
                @SerialName("is_day")
                val isDay: Int, // 0
                val condition: ConditionDto,
                @SerialName("wind_mph")
                val windMph: Float, // 3.4
                @SerialName("wind_kph")
                val windKph: Float, // 5.4
                @SerialName("wind_degree")
                val windDegree: Int, // 281
                @SerialName("wind_dir")
                val windDir: String, // WNW
                @SerialName("pressure_mb")
                val pressureMb: Float, // 1025
                @SerialName("pressure_in")
                val pressureIn: Float, // 30.27
                @SerialName("precip_mm")
                val precipMm: Float, // 0.13
                @SerialName("precip_in")
                val precipIn: Float, // 0.01
                @SerialName("snow_cm")
                val snowCm: Float, // 0
                val humidity: Int, // 84
                val cloud: Int, // 12
                @SerialName("feelslike_c")
                val feelslikeC: Float, // 5.2
                @SerialName("feelslike_f")
                val feelslikeF: Float, // 41.4
                @SerialName("windchill_c")
                val windchillC: Float, // 5.2
                @SerialName("windchill_f")
                val windchillF: Float, // 41.4
                @SerialName("heatindex_c")
                val heatindexC: Float, // 6.1
                @SerialName("heatindex_f")
                val heatindexF: Float, // 42.7
                @SerialName("dewpoint_c")
                val dewpointC: Float, // 3.6
                @SerialName("dewpoint_f")
                val dewpointF: Float, // 38.5
                @SerialName("will_it_rain")
                val willItRain: Int, // 0
                @SerialName("chance_of_rain")
                val chanceOfRain: Int, // 0
                @SerialName("will_it_snow")
                val willItSnow: Int, // 0
                @SerialName("chance_of_snow")
                val chanceOfSnow: Int, // 0
                @SerialName("vis_km")
                val visKm: Float, // 10
                @SerialName("vis_miles")
                val visMiles: Float, // 6
                @SerialName("gust_mph")
                val gustMph: Float, // 6.5
                @SerialName("gust_kph")
                val gustKph: Float, // 10.5
                val uv: Float // 0.1
            )
        }
    }
}