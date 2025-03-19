package ar.edu.unsam.algo2

import java.time.LocalDate
import java.time.temporal.ChronoUnit

class Usuario(
    val nombre: String,
    val apellido: String,
    val username: String,
    val password: String,
    val fechaNacimiento: LocalDate,
){

    var ingredientesPreferidos : MutableSet<Ingrediente> = mutableSetOf()
    var ingredientesProhibidos : MutableSet<Ingrediente> = mutableSetOf()

    fun agregarPreferido(ingrediente: Ingrediente){
        require(!ingredientesProhibidos.contains(ingrediente))
        ingredientesPreferidos.add(ingrediente)
    }

    fun agregarProhibido(ingrediente: Ingrediente){
        require(!ingredientesPreferidos.contains(ingrediente))
        ingredientesProhibidos.add(ingrediente)
    }
    //Metodo para obtener la edad - testear
    fun obtenerEdad() = ChronoUnit.YEARS.between(fechaNacimiento, LocalDate.now())
}