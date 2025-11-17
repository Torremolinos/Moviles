package com.example.myapplication.pantallas

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import com.example.myapplication.data.Practicas

@Composable
fun NavegacionFicheros( modifier: Modifier = Modifier){

    val listaPracticas = listOf(
        Practicas("Calculadora"),
        Practicas("Lemonide"),
        Practicas("Seleccion de coffie"),
        Practicas("Comunidades"),
        Practicas("Notificaciones"),
        Practicas("Tirar dado"),
        Practicas("Login Instragram"),
        Practicas("Cantidad de azúcar"),
    )

    LazyColumn(modifier.fillMaxSize()){
        item {
            Text(text = "Lista de enlaces",
                fontSize = 35.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = modifier.fillMaxWidth()
            )
        }
        items(listaPracticas){
            listaPracticas -> TarjetasTareas(listaPracticas)
        }
    }
}