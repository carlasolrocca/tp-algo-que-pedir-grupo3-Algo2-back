package ar.edu.unsam.algo2

import org.uqbar.geodds.Point

data class Direccion(
    val calle: String = "",
    val altura: Int = 0,
    val ubicacion: Point = Point(0, 0)
)
