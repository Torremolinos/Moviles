import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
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
import androidx.compose.ui.unit.sp
import kotlin.random.Random
import com.example.myapplication.R

@Preview(showBackground = true)
@Composable
fun Lemonide(modifier: Modifier = Modifier) {
    var paso by remember { mutableStateOf(1) }
    var exprimidasRestantes by remember { mutableStateOf(0) }

    val imagen = when (paso) {
        1 -> R.drawable.lemon_tree
        2 -> R.drawable.lemon_squeeze
        3 -> R.drawable.lemon_drink
        else -> R.drawable.lemon_restart
    }

    val texto = when (paso) {
        1 -> "Toca el limonero para recoger un limón"
        2 -> "¡Apreta para exprimir el limon!"
        3 -> "Toca para beber tu limonada"
        else -> "Toca para llenar de nuevo tu vaso"
    }

    // Colores RGB dados
    val colorFondo = Color(red = 173 / 255f, green = 244 / 255f, blue = 230 / 255f)
    val colorBorde = Color(red = 105 / 255f, green = 205 / 255f, blue = 216 / 255f)


    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Yellow)
            .padding(10.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Limonada",
            color = Color.Black,
            fontSize = 30.sp
        )
    }


    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {



        Spacer(modifier = Modifier.height(16.dp))

        Image(
            painter = painterResource(id = imagen),
            contentDescription = texto,
            modifier = Modifier
                .size(200.dp).background(colorFondo).size(250.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                when (paso) {
                    1 -> {
                        paso = 2
                        exprimidasRestantes = Random.nextInt(2, 7)
                    }
                    2 -> {
                        if (exprimidasRestantes > 1) {
                            exprimidasRestantes--
                        } else {
                            paso = 3
                        }
                    }
                    3 -> {
                        paso = 4
                    }
                    4 -> {
                        paso = 1
                    }
                }
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent,
                contentColor = Color.Black
            ),
            elevation = null
                ) {
            Text(text = texto)
        }
    }
}
