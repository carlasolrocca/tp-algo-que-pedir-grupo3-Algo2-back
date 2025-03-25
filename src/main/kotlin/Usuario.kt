package ar.edu.unsam.algo2

import java.time.LocalDate
import java.time.temporal.ChronoUnit

class Usuario(
    val nombre: String = "",
    val apellido: String = "",
    val direccion: Direccion = Direccion(),
    val username: String = "",
    val password: String = "",
    val fechaNacimiento: LocalDate = LocalDate.now(),
    val distanciaMaximaCercana: Double = 0.0,
    var fechaUltimoPedido: LocalDate = LocalDate.now()
) {

    var ingredientesPreferidos: MutableSet<Ingrediente> = mutableSetOf()
    var ingredientesProhibidos: MutableSet<Ingrediente> = mutableSetOf()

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
        val distancia = direccion.ubicacion.distance(local.direccion.ubicacion)
        return distancia <= distanciaMaximaCercana
    }

    fun confirmarPedido(local: Local) {
        local.aPuntuar = true
        fechaUltimoPedido = LocalDate.now()
    }

    fun estaATiempoDePuntuar(): Boolean = ChronoUnit.DAYS.between(fechaUltimoPedido, LocalDate.now()) <= 7

    fun emitirPuntajeAlLocal(local: Local, puntaje: Double) {
        if (local.aPuntuar && estaATiempoDePuntuar()) {
            local.suPuntuacion(puntaje)
        } else {
            local.aPuntuar = false
        }
    }
}
