package com.example.myapplication.navegacion

package com.example.myapplication.navegacion

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.pantallas.Pantalla1
import com.example.myapplication.pantallas.Pantalla2

@Composable
fun NavigationHostPracticas(){
    val navigationController = rememberNavController()
    NavHost(
        navController = navigationController,
        startDestination = "Navegacion"
    )
    {
        composable(Rutas.Dado.rutas){DAdp(navigationController)}
        composable(Rutas.Pantalla2.route){Pantalla2(navigationController)}
    }
}