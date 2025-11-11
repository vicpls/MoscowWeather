package com.rs.moscowweather.ui.main.composable

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TitleSkeleton(){
    val infiniteTransition = rememberInfiniteTransition(label = "skeleton")
    val alpha by infiniteTransition.animateFloat(
        initialValue = 0.3f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "alpha"
    )
    
    Column(Modifier.fillMaxWidth().padding(20.dp)) {
        Spacer(
            Modifier
                .align(Alignment.CenterHorizontally)
                .padding(vertical = 16.dp)
                .fillMaxWidth(0.5f)
                .height(30.dp)
                .background(Color.LightGray.copy(alpha = alpha))
        )
        Box(Modifier.fillMaxWidth()){
            Spacer(
                Modifier
                    .fillMaxWidth(0.1f)
                    .height(20.dp)
                    .background(Color.LightGray.copy(alpha = alpha))
            )
            Spacer(
                Modifier
                    .align(Alignment.TopCenter)
                    .fillMaxWidth(0.4f)
                    .height(20.dp)
                    .background(Color.LightGray.copy(alpha = alpha))
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TitleSkeletonStatic(){
    Column(Modifier.fillMaxWidth().padding(20.dp)) {
        Spacer(
            Modifier.align(Alignment.CenterHorizontally)
                .padding(vertical = 16.dp)
                .fillMaxWidth(0.5f)
                .height(30.dp)
                .background(Color.LightGray)
        )
        Box(Modifier.fillMaxWidth()){
            Spacer(Modifier.fillMaxWidth(0.1f).height(20.dp)
                .background(Color.LightGray))
            Spacer(
                Modifier.align(Alignment.TopCenter)
                    .fillMaxWidth(0.4f)
                    .height(20.dp)
                    .background(Color.LightGray))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TitlePreview(){
    Title("Moscow", "11:34", "5 november")
}


@Composable
fun Title(city: String, time: String, date: String){
    Column(Modifier.fillMaxWidth().padding(20.dp)) {
        Text(city, Modifier.align(Alignment.CenterHorizontally).padding(vertical = 16.dp), fontSize = 24.sp)
        Box(Modifier.fillMaxWidth()){
            Text(time)
            Text(date, Modifier.align(Alignment.TopCenter) )
        }
    }
}