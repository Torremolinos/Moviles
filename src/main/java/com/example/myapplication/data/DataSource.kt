package com.example.myapplication.data

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import com.example.myapplication.R
import com.example.myapplication.pantallas.TarjetasCursosPruebas

@Composable
fun MostrarCursos(modifier: Modifier = Modifier){
    val cursos = listOf(
        Curso("Arquitectura", 58, R.drawable.architecture),
        Curso("Artesanía", 121, R.drawable.crafts),
        Curso("Negocios", 78, R.drawable.business),
        Curso("Cocina", 118, R.drawable.culinary),
        Curso("Diseño", 423, R.drawable.design),
        Curso("Moda", 92, R.drawable.fashion),
        Curso("Cine", 165, R.drawable.film),
        Curso("Videojuegos", 164, R.drawable.gaming),
        Curso("Dibujo", 326, R.drawable.drawing),
        Curso("Estilo de vida", 305, R.drawable.lifestyle),
        Curso("Música", 212, R.drawable.music),
        Curso("Pintura", 172, R.drawable.painting),
        Curso("Fotografía", 321, R.drawable.photography),
        Curso("Tecnología", 118, R.drawable.tech)
    )
    Column() {
        Text(
            text = "Lista de cursos",
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = modifier.fillMaxSize()
        ) {
                items(cursos) { curso ->
                TarjetasCursosPruebas(curso)
            }
        }
    }
}
