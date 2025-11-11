package com.rs.moscowweather.ui.main.composable

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.rs.moscowweather.domain.DayForecast
import com.rs.moscowweather.util.toStringValue


@Composable
fun DayForecast(day: DayForecast){

    val tempera = buildAnnotatedString {
        withStyle(style = SpanStyle(color = Color.Red)) { append(day.tempMax.asString()) }
        append(" / ")
        withStyle(style = SpanStyle(color = Color.Blue)) {append(day.tempMin.asString())}
    }

    with(day) {
        DayForecast(
            date,
            imgUrl,
            isChanceOfRain,
            chanceRain.asString(),
            precip.asString(),
            tempera,
            humidity.asString(),
            wind.asString()
        )
    }
}

@Composable
fun DayForecast(
    date: String,
    imgUrl: String,
    isChanceOfRain: Boolean,
    chanceRain: String,
    precip: String,         // мм, осадки
    tempera: AnnotatedString,
    humidity: String,
    wind: String,
) {
    Row(
        Modifier.padding(horizontal = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(date, Modifier.weight(0.15f), lineHeight = 16.sp)
        AsyncImage(imgUrl, null, Modifier.weight(0.18f))
        if (isChanceOfRain) {
            Column(Modifier.weight(0.18f)) {

                Text(chanceRain, fontSize = 12.sp, lineHeight = 14.sp)
                Text(precip, fontSize = 11.sp, lineHeight = 14.sp)
            }
        } else {
            Spacer(Modifier.weight(0.2f))
        }
        Text(tempera, Modifier.weight(0.2f))
        Text(humidity, Modifier.weight(0.15f))
        Text(text = wind, lineHeight = 16.sp,)
    }
}


@Preview(showBackground = true)
@Composable
fun DayForecastPreview(){

    val day1 =
        DayForecast(
            date = "1 апр",
            imgUrl = "https://cdn.weatherapi.com/weather/64x64/day/176.png",
            isChanceOfRain = true,
            chanceRain = "70%".toStringValue(),
            precip = "0.12мм".toStringValue(),
            tempMax = "+21".toStringValue(),
            tempMin = "-2".toStringValue(),
            humidity = "65%".toStringValue(),
            wind = "7м/с".toStringValue()
        )

    DayForecast(day1)

}