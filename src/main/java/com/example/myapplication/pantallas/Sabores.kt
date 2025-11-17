package com.example.myapplication.pantallas

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun TusSabores(modifier: Modifier = Modifier){

    val sabores = listOf(
        "Chocolate Fudge" to "Rico chocolate con trozos de brownie.",
        "Stawberry Cheesecake" to "Delicioso Cheesecake de fresa.",
        "Vanilla Bean" to "Clásico sabor a vainilla.",
        "Mint Chocolate Chip" to "Refrescante menta con chispas",
        "Salted Caramel" to "Caremelo salado con remolinos."
    )

    val seleccionados = remember { mutableStateMapOf<String, Boolean>() }

    Column(
        modifier.fillMaxSize()
            .background(Color(0xFFFFF1F2))
            .padding(20.dp)

    ) {
        Spacer(modifier = Modifier.height(40.dp))

        Text(
            text = "Elige tus sabores",
            fontWeight = FontWeight.ExtraBold,
            fontSize = 30.sp,
            color = Color.DarkGray
        )
        Text(
            text = "Selecciona los sabores que te gustaría añadir a tu pedido. Puedes elegir más de uno.",
            color = Color.Gray
        )

        Spacer(Modifier.height(20.dp))

        LazyColumn {
            items(sabores) {
                (nombre,descripcion) ->
                val isSelected = seleccionados[nombre] ?: false

                Card(
                    Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(
                        1.dp,
                        if (isSelected) Color.Magenta else Color.LightGray
                    )
                ) {
                    Row (
                        Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ){
                        Column(Modifier.weight(1f)) {
                            Text(
                                text = nombre,
                                fontWeight = FontWeight.Bold,
                                color = Color.DarkGray
                            )

                            Text(
                                text = descripcion,
                                color = Color.Gray
                            )
                        }
                        Checkbox(
                            checked = isSelected,
                            onCheckedChange = { seleccionados[nombre] = it },
                            colors = CheckboxDefaults.colors(
                                checkedColor = Color.Magenta
                            )
                        )
                    }
                }
            }
        }
        Button(
            onClick = {},
            modifier
                .fillMaxWidth()
                .padding(20.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor =
                    Color.Magenta
            )
        ) {
            Text(
                text = "Pendiente de recogida",
                fontSize = 20.sp,
                color = Color.White
            )
        }
    /*    ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded})
        {
            TextField(
                value = opcion,
                onValueChange = {},
                readOnly = true,
                modifier = Modifier
                    .menuAnchor(type = ExposedDropdownMenuAnchorType.PrimaryEditable)
                    .fillMaxWidth(),
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)},
                placeholder = { }
            )
        }*/
    }
}

