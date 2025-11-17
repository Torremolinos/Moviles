package com.example.myapplication.navegacion

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.pantallas.Pantalla1
import com.example.myapplication.pantallas.Pantalla2

@Composable
fun NavigationHost(){
    val navigationController = rememberNavController()
    NavHost(
        navController = navigationController,
        startDestination = "Pantalla1"
    )
    {
        composable(Routes.Pantalla1.route){Pantalla1(navigationController)}
        composable(Routes.Pantalla2.route){Pantalla2(navigationController)}
    }
}