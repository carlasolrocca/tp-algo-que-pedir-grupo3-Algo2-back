package ar.edu.unsam.algo2

import com.sun.security.auth.UserPrincipal
import java.time.LocalDate
import java.time.temporal.ChronoUnit


class Usuario(
    val nombre: String = "",
    val apellido: String = "",
    var direccion: Direccion = Direccion(),
    val username: String = "",
    val password: String = "",
    val fechaNacimiento: LocalDate = LocalDate.now(),
    var distanciaMaximaCercana: Double = 0.0,
    var fechaUltimoPedido: LocalDate = LocalDate.now(),
    val fechaCreacionCuenta: LocalDate = LocalDate.now(),
    var tipoDeUsuario: UsuarioStrategy = usuarioVeganoStrategy()
) {

    val ingredientesPreferidos: MutableSet<Ingrediente> = mutableSetOf()
    val ingredientesProhibidos: MutableSet<Ingrediente> = mutableSetOf()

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

    //Metodo para obtener la edad
    fun obtenerEdad() = ChronoUnit.YEARS.between(fechaNacimiento, LocalDate.now())

    fun esLocalCercano(local: Local): Boolean {
        val distancia = direccion.distanciaCon(local.direccion)
        return distancia <= distanciaMaximaCercana
    }

    fun confirmarPedido(local: Local) {
        local.aPuntuar = true
        fechaUltimoPedido = LocalDate.now()
        //agregar una lista con locales a los q le pidio
    }

    fun estaATiempoDePuntuar(): Boolean = ChronoUnit.DAYS.between(fechaUltimoPedido, LocalDate.now()) <= 7

    fun emitirPuntajeAlLocal(local: Local, puntaje: Double) {
        if (local.aPuntuar && estaATiempoDePuntuar()) {
            local.suPuntuacion(puntaje)
        } else {
            throw UsuarioException.LocalAPuntuarVencido()
        }
    }
    
    //elimino ingrediente de set de preferidos
    fun eliminarPreferido(ingrediente: Ingrediente) {
        ingredientesPreferidos.remove(ingrediente)
    }

    //elimino ingrediente de set de prohibidos
    fun eliminarProhibido(ingrediente: Ingrediente) {
        ingredientesPreferidos.remove(ingrediente)
    }

    //* Metodo que devuelve el tiempo que lleva registrado en la plataforma
    fun antiguedadEnPlataforma() = ChronoUnit.YEARS.between(fechaCreacionCuenta, LocalDate.now())

    fun aceptaPlato(plato: Plato):Boolean{
        val prohibido : Set<Ingrediente> = plato.listaDeIngredientes.intersect(ingredientesProhibidos)
        if (prohibido.isNotEmpty()){
            throw UsuarioException.IngredienteProhibido(prohibido.first())
        }
        return tipoDeUsuario.aceptaPlato(this, plato)
    }

    fun aceptaPedido(pedido: Pedido): Boolean{
        return pedido.platosDelPedido.all{plato -> this.aceptaPlato(plato)}
    }

}


