package ar.edu.unsam.algo2

class Local(
    val nombre: String = "",
    val direccion: Direccion = Direccion(),
    var porcentajeSobreCadaPlato: Double = 0.0,
    var aPuntuar: Boolean = false,
    var puntuacionTotal: Double = 0.0,
    var porcentajeRegaliasDeAutor: Double = 0.0,
){
    val mediosDePago: MutableList<MedioDePago> = mutableListOf()
    val platosDelLocal: MutableList<Plato> = mutableListOf()
    val RANGO_PUNTUACION_LOCAL = 4.0..5.0                   //El local define su rango de puntuacion para ser confiable

    val puntuacionUsuarios = mutableListOf(0.0)

    fun suPuntuacion (puntaje: Double) {
        if (puntaje in 1.0..5.0) {
        puntuacionUsuarios.add(puntaje) }
        puntuacionTotal = calcularPromedioPuntuacion()
    }

    fun calcularPromedioPuntuacion(): Double {
        return if (puntuacionUsuarios.isNotEmpty()){
            puntuacionUsuarios.sum() / puntuacionUsuarios.size
        } else { 0.0 }
    }

    //** Metodo que retorna si el local es confiable o no
    fun esConfiable(): Boolean = puntuacionTotal in RANGO_PUNTUACION_LOCAL

    //** Manejo de la coleccion platos pertenecientes al Local
    fun agregarPlato(plato: Plato) {
        if (!platosDelLocal.contains(plato)) {
            platosDelLocal.add(plato)
        }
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