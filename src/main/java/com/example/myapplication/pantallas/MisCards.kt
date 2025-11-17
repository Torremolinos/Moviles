package com.example.myapplication.pantallas

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.R
import com.example.myapplication.data.Comunidad
import com.example.myapplication.data.Curso
import com.example.myapplication.data.Practicas
import com.example.myapplication.ui.theme.PurpleGrey40

@Preview(showBackground = true)
@Composable

fun Tarjeta(modifier: Modifier = Modifier){

    Card (modifier
        .fillMaxWidth()
        .padding(8.dp)){
        Row {
            Image(painter = painterResource(id = R.drawable.bd_principado_de_asturias),
                contentScale = ContentScale.Crop,
                contentDescription = "Bandera de Asturias"
            )
            Column {
                Text(text = "Principado de Asturias",
                fontSize= 20.sp,
                fontWeight = FontWeight.Bold,
                modifier= modifier.padding(4.dp)
                )

                Text(text = "Oviedo",
                    fontSize = 18.sp,
                    modifier = modifier.padding(4.dp)
                )

            }
        }
    }
}

@Composable

fun TarjetaComunidad(comunidad: Comunidad, modifier: Modifier = Modifier) {

    Card(modifier
        .fillMaxWidth()
        .padding(8.dp)) {
        Row {
            Image(
                painter = painterResource(id = comunidad.bandera),
                contentScale = ContentScale.Crop,
                contentDescription = "Bandera de ${comunidad.nombre}"
            )
            Column {
                Text(
                    text = comunidad.nombre,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = modifier.padding(4.dp)
                )

                Text(
                    text = comunidad.capital,
                    fontSize = 18.sp,
                    modifier = modifier.padding(4.dp)
                )

            }
        }
    }
}

@Composable
fun TarjetasCursosPruebas(curso : Curso, modifier: Modifier = Modifier){


    Card (modifier
        .fillMaxWidth()
        .padding(8.dp)
    ){
        Row {
            Image(painter = painterResource(id = curso.imagen),
                contentScale = ContentScale.Crop,
                modifier = modifier.defaultMinSize(68.dp, 68.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentDescription = curso.nombre_curso
            )
            Column  (modifier= Modifier.padding(
                start = 18.dp,
                top= 18.dp,
                end = 18.dp
            )) {
                Text(text = curso.nombre_curso,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = modifier.padding(
                        bottom = 8.dp
                    )
                )
                Row  (verticalAlignment = Alignment.CenterVertically){
                    Image(painter = painterResource(id = R.drawable.ic_grain),
                        contentScale = ContentScale.Crop,
                        contentDescription = "Fotografía de ${curso.nombre_curso}",
                        modifier = modifier.padding(
                            end = 8.dp
                        ),
                        colorFilter = ColorFilter.tint(PurpleGrey40)
                    )
                    Text(text = "${curso.plazas_curso}",
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
            }
        }
    }
}


@Composable

fun TarjetaCursos(modifier: Modifier = Modifier) {

    Card (modifier
        .fillMaxWidth()
        .padding(8.dp)
    ){
        Row {
            Image(painter = painterResource(id = R.drawable.architecture),
                contentScale = ContentScale.Crop,
                modifier = modifier.defaultMinSize(68.dp, 68.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentDescription = "Fotografía"
            )
            Column  (modifier= Modifier.padding(
                start = 18.dp,
                top= 18.dp,
                end = 18.dp
            )) {
                Text(text = "Photography",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = modifier.padding(
                        bottom = 8.dp
                    )
                )
                Row  (verticalAlignment = Alignment.CenterVertically){
                    Image(painter = painterResource(id = R.drawable.ic_grain),
                        contentScale = ContentScale.Crop,
                        contentDescription = "Fotografía",
                        modifier = modifier.padding(
                            end = 8.dp
                        ),
                        colorFilter = ColorFilter.tint(PurpleGrey40)
                    )
                    Text(text = "321",
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
            }
        }
    }
}



@Composable
fun TarjetasTareas(practicas: Practicas, modifier: Modifier = Modifier){
    Card (modifier
        .fillMaxWidth()
        .padding(8.dp)
    ){
        Row {
            Image(painter = painterResource(id = R.drawable.architecture),
                contentScale = ContentScale.Crop,
                modifier = modifier.defaultMinSize(68.dp, 68.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentDescription = "Fotografía"
            )
            Column  (modifier= Modifier.padding(
                start = 18.dp,
                top= 18.dp,
                end = 18.dp
            )) {
                Text(text = "Photography",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = modifier.padding(
                        bottom = 8.dp
                    )
                )
                Row  (verticalAlignment = Alignment.CenterVertically){
                    Image(painter = painterResource(id = R.drawable.ic_grain),
                        contentScale = ContentScale.Crop,
                        contentDescription = "Fotografía",
                        modifier = modifier.padding(
                            end = 8.dp
                        ),
                        colorFilter = ColorFilter.tint(PurpleGrey40)
                    )
                    Text(text = "321",
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
            }
        }
    }
}