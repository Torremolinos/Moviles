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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.myapplication.R
import com.example.myapplication.data.Comunidad

@Preview(showBackground = true)
@Composable
fun MostrarComunidades(modifier: Modifier = Modifier){
    val listaComunidades= listOf(
        Comunidad("Andalucía", "Sevilla", R.drawable.bd_andalucia),
        Comunidad("Aragon", "Zaragoza", R.drawable.bd_arag_n),
        Comunidad("Cataluña", "Barcelona", R.drawable.bd_barcelona),
        Comunidad("Canarias", "Santa Cruz/Las Palmas", R.drawable.bd_canarias),
        Comunidad("Cantabria", "Santander", R.drawable.bd_cantabria),
        Comunidad("Castilla-La Mancha", "Toledo", R.drawable.bd_castilla_la_mancha),
        Comunidad("Castilla y León", "Valladolid", R.drawable.bd_castilla_le_n),
        Comunidad("Comunidad valenciana", "Valencia", R.drawable.bd_comunidad_valenciana),
        Comunidad("Extremadura", "Mérida", R.drawable.bd_extremadura),
        Comunidad("Galicia", "Santiago de Compostela", R.drawable.bd_galicia),
        Comunidad("Islas Baleares", "Palma de Mallorca", R.drawable.bd_islas_baleares),
        Comunidad("La rioja", "Logroño", R.drawable.bd_la_rioja),
        Comunidad("Comunidad de Madrid", "Madrid", R.drawable.bd_madrid),
        Comunidad("Región de Murcia", "Murcia", R.drawable.bd_murcia),
        Comunidad("Navarra", "Pamplona", R.drawable.bd_navarra),
        Comunidad("País Vasco", "Vitoria", R.drawable.bd_pais_vasco),
        Comunidad("Principado de Asturias", "Oviedo", R.drawable.bd_principado_de_asturias)
    )

    LazyColumn(modifier.fillMaxSize()){
        item {
            Text(text = "Lista de comunidades",
            fontSize = 35.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = modifier.fillMaxWidth()
                )
        }
        items(listaComunidades){
            comunidad -> TarjetaComunidad(comunidad)
        }
    }
}