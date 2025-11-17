package com.example.myapplication.pantallas

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview(showBackground = true)
@Composable
fun LoginInstagram(){

    Box(
        Modifier
            .fillMaxSize()
            .padding(8.dp)
    ){
        Cabecera(Modifier.align (Alignment.TopEnd))
        Cuerpo(Modifier.align (Alignment.Center))
        Pie(Modifier.align (Alignment.BottomCenter))
    }
}


fun Cabecera(modifier: Modifier){
    
}

fun Cuerpo(modifier: Modifier){

}

fun Pie(modifier: Modifier){

}