package com.example.mega_super_league2

data class Equipo(
    val id: String,
    val nombre: String,
    val imagen: String,
    var esFavorito: Boolean = false
)

data class Liga(
    val id: String,
    val nombre: String,
    val pais: String,
    var imagen: String = ""
)
