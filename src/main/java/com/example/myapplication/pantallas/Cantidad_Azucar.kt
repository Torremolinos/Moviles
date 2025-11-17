package com.example.myapplication.pantallas

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.R

@Preview(showBackground = true)
@Composable
fun Azucar (modifier: Modifier = Modifier){
    var posicionSlider by remember { mutableFloatStateOf(1F) }
    Column(
        Modifier
            .fillMaxSize()
            .background(color = Color(237, 232, 208))
            .padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Indica el azúcar deseado",
            fontSize = 25.sp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp),
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.Bold
        )
        Image(
            painter = painterResource(id = R.drawable.cafe), contentDescription = "Café",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .clip(shape = RoundedCornerShape(20.dp))
                .fillMaxWidth()
        )
        Card(
            modifier.fillMaxWidth()
                .padding(top = 35.dp, bottom = 50.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)

        ) {
            Text(
                text = "Cantidad de azúcar",
                modifier = Modifier.padding(20.dp)
            )
            Slider(
                value = posicionSlider,
                onValueChange = {posicionSlider = it},
                valueRange = 1f..4f,
                steps = 3,
                modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
                colors = SliderDefaults.colors(
                    thumbColor = Color(red = 139, green = 69, blue = 19),
                    activeTrackColor = Color(red = 139, green = 69, blue = 19),
                    inactiveTrackColor = Color(red = 237, green = 232, blue = 208)
                )

            )
            Row (
                Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ){
                Text(
                    text = "Sin azúcar",
                    color = Color.Gray
                )
                Text(
                    text = "Extra dulce",
                    color = Color.Gray
                )
            }
        }
        Button(
            onClick = {},
            modifier
                .fillMaxWidth()
                .padding(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(139,69,19))
        ) {
            Text(
                text = "Continue",
                fontSize = 20.sp,
                color = Color.White
            )
        }
    }
}