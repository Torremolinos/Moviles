
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Preview(showBackground = true)
@Composable
fun Notificaciones(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFD3D3D3))
            .padding(16.dp)

    ) {
        Card (modifier.fillMaxSize(),
            colors = CardDefaults.cardColors(Color.White),
            shape = RoundedCornerShape(16.dp)
        ){

            Column(
                modifier = modifier.padding(15.dp)
            ) {
                Text(
                    text = "Notificaciones",
                    fontSize = 35.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)
                )


                Text(
                    text = "Activa o desactiva las notificaciones según tus preferencias",
                    fontSize = 20.sp,
                    modifier = Modifier.padding(bottom = 32.dp)
                )


                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) /*esto rellena lo de dentro*/
                    {
                        Text(
                            text = "Notificaciones de mensajes",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Activa o desactiva las notificaciones según tus preferencias.",
                        )
                    }
                    var mensajes by remember { mutableStateOf(false) }
                    Switch(
                        checked = mensajes,
                        onCheckedChange = { mensajes = it },
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = Color(100, 149, 237) // Cornflower Blue
                        )
                    )
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Notificaciones de promociones",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Recibir alertas cuando haya promociones disponibles",

                            )
                    }
                    var promociones by remember { mutableStateOf(true) }
                    Switch(
                        checked = promociones,
                        onCheckedChange = { promociones = it },
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = Color(100, 149, 237)
                        )
                    )
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Notificaciones de novedades",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Recibir alertas cuando hay novedades o actualizaciones",

                            )

                    }
                    var novedades by remember { mutableStateOf(false) }
                    Switch(
                        checked = novedades,
                        onCheckedChange = { novedades = it },
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = Color(100, 149, 237)
                        )
                    )
                }
            }
        }
            }

}