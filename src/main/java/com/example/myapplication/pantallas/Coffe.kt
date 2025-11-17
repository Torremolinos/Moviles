package com.example.myapplication.pantallas

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview(showBackground = true)
@Composable

fun Cafe(modifier: Modifier = Modifier) {

var selectedCoffe by rememberSaveable { mutableStateOf(value = "") }
val coffees = listOf(
    "Café americano" to "Strong black coffee",
    "Café con leche" to "Coffee with hot milk",
    "Cappuccino" to "Coffe with milk foam",
    "Latte" to "Coffe with milk and a touch of foam",
    "Mocaccino" to "Coffee with chocolate and milk",
)


    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(red = 237, green = 232,208))
            .padding(20.dp)
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth().weight(1f)
                .background(color = Color(red = 237, green = 232, blue = 208))
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {

            item {
                Text(
                    text = "Select your coffe",
                    color = Color(red = 139, green = 69, blue = 19),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            items(coffees){ (nombre,description)->
                val isSelected = selectedCoffe == nombre
                Card(
                    Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(width = 1.dp, color = if (!isSelected)Color.LightGray
                    else Color(red = 139, green = 69, blue = 19))
                ) {
                    Row(
                       modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp)
                    ){
                     Column(Modifier.weight(1f)) {
                         Text(
                             text = nombre,
                             fontWeight = FontWeight.Bold
                         )
                         Text(
                             text = description,
                             color = Color.Gray
                         )
                     }
                        RadioButton(
                            selected = isSelected,
                            onClick = {selectedCoffe = nombre},
                            colors = RadioButtonDefaults.colors(Color(red = 139,green=69,blue=19))
                        )
                    }
                }
            }
        }
        Button(onClick = {},
            modifier.fillMaxWidth().padding(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(139,69,19))) {
            Text(text = "Continue",
                fontSize = 20.sp,
                color = Color.White)
        }
    }
}