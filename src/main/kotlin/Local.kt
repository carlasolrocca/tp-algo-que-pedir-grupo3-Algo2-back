package ar.edu.unsam.algo2

import java.time.LocalDate
import java.time.temporal.ChronoUnit

class Local(
    val nombre: String = "",
    val direccion: Direccion = Direccion(),
    var porcentajeSobreCadaPlato: Double = 0.0,
    var aPuntuar: Boolean = false,
    var porcentajeRegaliasDeAutor: Double = 0.0,
    var fechaUltimoPedido: LocalDate = LocalDate.now().minusDays(7)
){
    val mediosDePago: MutableSet<MedioDePago> = mutableSetOf()
    val platosDelLocal: MutableList<Plato> = mutableListOf()
    val RANGO_PUNTUACION_LOCAL = 4.0..5.0                   //El local define su rango de puntuacion para ser confiable

    val puntuacionUsuarios = mutableListOf<Double>()

    fun estaATiempoDePuntuar(): Boolean = ChronoUnit.DAYS.between(fechaUltimoPedido, LocalDate.now()) <= 7

    fun sumarPuntuacion (puntaje: Double) {
        if (puntaje in 1.0..5.0) {
        puntuacionUsuarios.add(puntaje)
        } else { throw(LocalException.puntajeFueraDeRango()) }

    }

    fun calcularPromedioPuntuacion(): Double {
        return if (puntuacionUsuarios.isNotEmpty()){
            puntuacionUsuarios.average()
        } else { 0.0 }
    }

    //** Metodo que retorna si el local es confiable o no
    fun esConfiable(): Boolean = this.calcularPromedioPuntuacion() in RANGO_PUNTUACION_LOCAL

    //** Manejo de la coleccion platos pertenecientes al Local
    fun agregarPlato(plato: Plato) {
        if (platosDelLocal.contains(plato)) throw LocalException.platoYaAgregado()
        platosDelLocal.add(plato)
    }
    fun eliminarPlato(plato: Plato) {
        if (platosDelLocal.contains(plato)) {
            platosDelLocal.remove(plato)
        }
    }

    //** Manejo de la coleccion de medios de pago aceptados por el Local
    fun agregarMedioDePago(medio: MedioDePago) {
        if (!mediosDePago.contains(medio)) {
            mediosDePago.add(medio)
        }
    }
    fun eliminarMedioDePago(medio: MedioDePago) {
        if (mediosDePago.contains(medio)) {
            mediosDePago.remove(medio)
        }
    }
}