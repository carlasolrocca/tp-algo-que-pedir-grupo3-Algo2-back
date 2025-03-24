package ar.edu.unsam.algo2

import java.math.BigDecimal

data class Direccion(
    val calle: String,
    val altura: Int,
    val ubicacion: Coordenada
)

data class Coordenada(
    val Xlatitud: BigDecimal,
    val Ylongitud: BigDecimal
)
