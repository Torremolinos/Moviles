package com.example.myapplication.pantallas

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Spacer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapplication.R
import kotlin.random.Random

@Preview(showBackground = true)
@Composable
fun Dado(modifier: Modifier = Modifier){

    var numeroDado by remember { mutableStateOf(1) }

    val imagenDado = when (numeroDado) {
        1 -> R.drawable.dado_1
        2 -> R.drawable.dado_2
        3 -> R.drawable.dado_3
        4 -> R.drawable.dado_4
        5 -> R.drawable.dado_5
        else -> R.drawable.dado_6
    }

    Column (modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
        )

    {
        Image(
            painter = painterResource(id = imagenDado),
            contentDescription = "Dado número $numeroDado",
            modifier = Modifier.size(150.dp)
        )
        Spacer(modifier = Modifier.size(10.dp))

        Button(
            onClick = { numeroDado = Random.nextInt(1, 7) },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Magenta,
                contentColor = Color.White
            )
        ) {
            Text(text = "¡Tira el dado!")
        }
    }
}