package com.example.myapplication.navegacion

sealed class Rutas (val rutas: String) {
    object Calculadora : Rutas("Calculadora")
    object Cantidad_Azucar : Rutas ( "Cantidad_Azucar")
    object Coffe : Rutas("Coffe")
    object Comunidades : Rutas("Comunidades")
    object Dado : Rutas("Dado")


}