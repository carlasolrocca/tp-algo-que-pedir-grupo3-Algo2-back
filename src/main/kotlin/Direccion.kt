package ar.edu.unsam.algo2

import java.awt.Point
import java.math.BigDecimal

data class Direccion(
    val calle: String,
    val altura: Int,
    val ubicacion: Point
)

var local = Local().apply{
    nombre = "Localcito"
    direccion= Direccion("Lomitas", 123,  )
}
