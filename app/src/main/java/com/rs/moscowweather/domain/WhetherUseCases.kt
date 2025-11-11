package com.rs.moscowweather.domain

import androidx.annotation.StringRes
import com.rs.core.ForecastDay
import com.rs.core.WhetherForecast
import com.rs.data.IResourceRepo
import com.rs.data.IWhetherFcRepo
import com.rs.moscowweather.R
import com.rs.moscowweather.util.StringValue
import dagger.hilt.android.scopes.ViewModelScoped
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale
import javax.inject.Inject
import kotlin.math.roundToInt

interface IWhetherUseCase {
    suspend fun getWhetherForecastUseCase(coordinates: String): WhetherForecast
    fun extractDaysWhetherUseCase(days: List<ForecastDay>): DayItems
    fun extractHourWhetherUseCase(day: ForecastDay, afterTimeEpoch: ULong = 0UL): HourItems
    fun WhetherForecast.toMainViewState(): WhetherForecastUi
}

@ViewModelScoped
class WhetherUseCases @Inject constructor(
    val wfcRepo: IWhetherFcRepo,
    val resRepo: IResourceRepo,
) : IWhetherUseCase {
    override suspend fun getWhetherForecastUseCase(coordinates: String) = wfcRepo.updateWhetherFc(coordinates)

    override fun WhetherForecast.toMainViewState() = WhetherForecastUi(
        city = location.name,
        time = current.lastUpdated.substringAfter(' '),
        date = dateFormat(
            current.lastUpdated.substringBefore(' '),
            R.string.title_day_template
        ),
        description = current.condition.text,
        imgUrl = addProtocol(current.condition.icon),
        temperature = resRepo.getString(R.string.day_big_temperature , temperatureFormat(current.tempC)),
        windMps = formatWindSpeed(current.windKph),
        windDir = current.windDir,
        feelsLikeC = current.feelslikeC.toString(),
        hourItems = extractHourWhetherUseCase(
            forecast.forecastday[0],
            current.lastUpdEpoch
        ),
        dayItems = extractDaysWhetherUseCase(forecast.forecastday)
    )

    override fun extractDaysWhetherUseCase(days: List<ForecastDay>): DayItems {
        return days.map{
            DayForecast(
                date = dateFormat(it.date, R.string.day_template),
                imgUrl = addProtocol(it.day.condition.icon),
                isChanceOfRain = it.day.dailyChanceOfRain != 0 ,
                chanceRain = StringValue.ResId(
                    R.string.chance_rain_template,
                    it.day.dailyChanceOfRain
                ),
                precip = StringValue.ResId(
                    R.string.precip_template,
                    it.day.totalprecipMm.toString()
                ),
                tempMax = StringValue.ResId(
                    R.string.day_forecast_temperature,
                    temperatureFormat(it.day.maxtempC.roundToInt())
                ),
                tempMin = StringValue.ResId(
                    R.string.day_forecast_temperature,
                    temperatureFormat(it.day.mintempC.roundToInt())
                ),
                humidity = StringValue.ResId(
                    R.string.humidity_template,
                    it.day.avghumidity,
                ),
                wind = formatWindSpeed(it.day.maxwindKph)
            )
        }
    }

    override fun extractHourWhetherUseCase(day: ForecastDay, afterTimeEpoch: ULong): HourItems {
        return day.hour.filter {
            it.timeEpoch > afterTimeEpoch
        }.map{
            HourForecast(
                hour = it.time.substringAfter(' '),
                iconUrl = addProtocol(it.condition.icon),
                temperature = temperatureFormat(it.tempC),
            )
        }
    }

    private fun dateFormat(date: String, @StringRes templateId: Int) = dateFormat(
        date,
        resRepo.getString(templateId)
    )

    private val tempTemplate = resRepo.getString(R.string.temp_template)
    private fun temperatureFormat(temperature: Number): String = temperatureFormat(
        temperature,
        tempTemplate
    )

    private fun addProtocol(url: String) : String {
        val res =  resRepo.getString(R.string.img_url_template, url)
        return res
    }

    private fun formatMs(speed: Float) = String.format(
        Locale.US,
        resRepo.getString(R.string.speed_template),
        speed
    )

    private fun formatWindSpeed(speed: Float) = StringValue.ResId(
        R.string.wind_template,
        formatMs(kphToMs(speed)))

    companion object {

        private fun kphToMs(speed: Float): Float = speed * 1000 / 3600

        fun temperatureFormat(temperature: Number, pattern: String): String {
            return if (temperature == 0) {
                "0"
            } else {
                val df = DecimalFormat(pattern, DecimalFormatSymbols(Locale.US))
                df.format(temperature)
            }
        }

        fun dateFormat(date: String, pattern: String): String = LocalDate
            .parse(date)
            .format(DateTimeFormatter.ofPattern(pattern))
    }
}

