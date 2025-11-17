package com.example.myapplication.pantallas

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme

@Preview(showBackground = true)
@Composable
fun BotonSimple(modifier: Modifier = Modifier){
    Button(onClick = {},
        colors= ButtonDefaults.buttonColors(contentColor = Color.Blue)
    ){
        Text(
            text = "Botón simple",
        fontSize= 30.sp
        )

    }
}

@Composable
fun MisBotones(modifier: Modifier = Modifier) {
    Column(
        modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    )
    { BotonSimple(modifier)
        Spacer(modifier.size(10.dp))
        BotonColor(modifier)
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
 fun MisBottonPreview(){
     MyApplicationTheme {
         MisBotones(modifier = Modifier)
     }
 }

@Composable
fun BotonColor(modifier: Modifier = Modifier){
    Button(
        onClick = {},
        colors = ButtonDefaults.buttonColors(contentColor = Color.Blue, containerColor = Color.Red)
    ) {
        Text(
            text = "Boton Simple",
            fontSize = 30.sp
        )
    }
}
@Composable
fun BotonBorde(modifier: Modifier = Modifier){
    Button(
        onClick = {},
        colors = ButtonDefaults.buttonColors(contentColor = Color.Blue, containerColor = Color.Red),
        border = BorderStroke(3.dp,Color.Green),
        contentPadding = PaddingValues(horizontal = 50.dp, vertical = 30.dp)
    ) {
        Text(
            text = "Boton Simple",
            fontSize = 30.sp
        )
    }
}



