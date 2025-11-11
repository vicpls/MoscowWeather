package com.rs.moscowweather.ui.main.composable

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.rs.moscowweather.R

@Composable
fun TodayWhether(
    description: String,
    imgUrl: String,
    temperature: String,
    feelsLikeC: String,
    windMps: String,
    windDir: String,
) {

    Card(Modifier.padding(horizontal = 8.dp)) {
        Column(Modifier.padding(12.dp)) {
            Text(text = description, fontWeight = FontWeight.Bold, letterSpacing = 1.sp, )

            Row(verticalAlignment = Alignment.CenterVertically) {
                AsyncImage(
                    imgUrl,
                    null,
                    Modifier
                        .height(48.dp)
                        .width(48.dp)
                        .padding(vertical = 6.dp)
                )
                //val gradus = "$temperature\u00B0"
                Text(
                    temperature,
                    Modifier.weight(0.2f),
                    textAlign = TextAlign.Center,
                    fontSize = 24.sp
                )
                Column(/*Modifier.weight(0.2f),*/ horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(windDir)
                    Text(windMps)
                }
            }

            Text(
                stringResource(
                    R.string.feels_like, feelsLikeC
                )
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun TodayWhetherPreview(){

    TodayWhether(

        "Partly cloudy",           //condition.text
        "https://cdn.weatherapi.com/weather/64x64/day/116.png",   // icon
        "7.1",                          // temp_c
        "4.6",                               // feelslike_c,
        "3 m/s",
        "WS"
    )
}