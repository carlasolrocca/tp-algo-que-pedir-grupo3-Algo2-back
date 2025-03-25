package ar.edu.unsam.algo2

import java.time.LocalDate
import java.time.temporal.ChronoUnit

class Usuario(
    val nombre: String,
    val apellido: String,
    val username: String,
    val password: String,
    val fechaNacimiento: LocalDate,
    val fechaCreacionCuenta: LocalDate = LocalDate.now()
){

    var ingredientesPreferidos : MutableSet<Ingrediente> = mutableSetOf()
    var ingredientesProhibidos : MutableSet<Ingrediente> = mutableSetOf()

    fun esIngredienteProhibido(ingrediente: Ingrediente) = ingredientesProhibidos.contains(ingrediente)
    fun esIngredientePreferido(ingrediente: Ingrediente) = ingredientesPreferidos.contains(ingrediente)

    fun agregarPreferido(ingrediente: Ingrediente) {
        if (esIngredienteProhibido(ingrediente)) {
            throw UsuarioException.IngredienteProhibido(ingrediente)
        }
        ingredientesPreferidos.add(ingrediente)
    }

    fun agregarProhibido(ingrediente: Ingrediente) {
        if (esIngredientePreferido(ingrediente)) {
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

    //* Metodo que devuelve el tiempo que lleva registrado en la plataforma
    fun antiguedadEnPlataforma() = ChronoUnit.YEARS.between(fechaCreacionCuenta, LocalDate.now())
}