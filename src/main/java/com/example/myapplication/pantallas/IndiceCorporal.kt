package com.example.myapplication.pantallas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview(showBackground = true)
@Composable
fun MasaCorporal(modifier: Modifier = Modifier)
{
    var peso by remember { mutableStateOf("") }
    var altura by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        // Zona pintada superior
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(25.dp)
                .background(MaterialTheme.colorScheme.primary), // color de fondo
            contentAlignment = Alignment.Center
        ) {
        }


        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Índice de Masa Corporal",
                fontSize = 24.sp,
                color = Color.Black,
                fontWeight = FontWeight.Bold
            )

            OutlinedTextField(
                value = peso,
                onValueChange = { peso = it },
                label = { Text("Introduce tu peso en kg") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = altura,
                onValueChange = { altura = it },
                label = { Text("Introduce tu estatura en metros") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(onClick = {
                val pesoNum = peso.toDoubleOrNull()
                val alturaNum = altura.toDoubleOrNull()
                if (pesoNum != null && alturaNum != null && alturaNum > 0) {
                    val imc = pesoNum / (alturaNum * alturaNum)

                    resultado = when {
                        imc < 16 -> "Delgadez severa"
                        imc < 17 -> "Delgadez moderada"
                        imc < 18.5 -> "Delgadez leve"
                        imc < 25 -> "Peso normal"
                        imc < 30 -> "Sobrepeso"
                        imc < 35 -> "Obesidad leve"
                        imc < 40 -> "Obesidad moderada"
                        else -> "Obesidad mórbida"
                    }
                } else {
                    resultado = "Introduce valores válidos"
                }
            }) {
                Text("Calcular")
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (resultado.isNotEmpty()) {
                Text(
                    resultado,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
