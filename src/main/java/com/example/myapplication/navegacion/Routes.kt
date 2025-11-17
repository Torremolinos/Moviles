package com.example.myapplication.navegacion


sealed class Routes(val route: String){
    object Pantalla1 : Routes("Pantalla1")
    object Pantalla2 : Routes("Pantalla2")
}