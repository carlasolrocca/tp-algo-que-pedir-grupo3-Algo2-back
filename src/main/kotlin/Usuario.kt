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

    //elimino ingrediente de set de preferidos
    fun eliminarPreferido(ingrediente: Ingrediente) {
        ingredientesPreferidos.remove(ingrediente)
    }

    //elimino ingrediente de set de prohibidos
    fun eliminarProhibido(ingrediente: Ingrediente) {
        ingredientesPreferidos.remove(ingrediente)
    }

    //Metodo para obtener la edad - testear
    fun obtenerEdad() = ChronoUnit.YEARS.between(fechaNacimiento, LocalDate.now())
}