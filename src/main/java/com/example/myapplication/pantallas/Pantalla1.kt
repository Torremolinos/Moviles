package com.example.myapplication.pantallas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavHostController



@Composable
fun Pantalla1(navigationController : NavHostController){

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(red =255 ,green= 255,blue=0)),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(
            onClick = { navigationController.navigate("Pantalla2")}
            ) {
            Text(
                text = "Pantalla2"
            )
        }
    }
}