package ar.edu.unsam.algo2

import java.awt.Point
import java.time.LocalDate
import java.time.temporal.ChronoUnit

class Usuario(
    val nombre: String,
    val apellido: String,
    val direccion: Direccion,
    val username: String,
    val password: String,
    val fechaNacimiento: LocalDate,
    val distanciaMaximaCercana: Double
){

    var ingredientesPreferidos : MutableSet<Ingrediente> = mutableSetOf()
    var ingredientesProhibidos : MutableSet<Ingrediente> = mutableSetOf()

    fun agregarPreferido(ingrediente: Ingrediente) {
        if (ingredientesProhibidos.contains(ingrediente)) {
            throw UsuarioException.IngredienteProhibido(ingrediente)
        }
        ingredientesPreferidos.add(ingrediente)
    }

    fun agregarProhibido(ingrediente: Ingrediente) {
        if (ingredientesPreferidos.contains(ingrediente)) {
            throw UsuarioException.IngredientePreferido(ingrediente)
        }
        ingredientesProhibidos.add(ingrediente)
    }
    //Metodo para obtener la edad
    fun obtenerEdad() = ChronoUnit.YEARS.between(fechaNacimiento, LocalDate.now())

    fun esLocalCercano(local: Local): Boolean {
        var distancia = direccion.coordenada.distance(local.direccion.coordenada)
        return distancia <= distanciaMaximaCercana
    }
}