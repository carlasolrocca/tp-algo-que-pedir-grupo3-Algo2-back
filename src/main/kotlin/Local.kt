package ar.edu.unsam.algo2

class Local(
    val nombre: String = "",
    val direccion: Direccion = Direccion(),
    var porcentajeSobreCadaPlato: Double = 0.0,
    var aPuntuar: Boolean = false,
    var puntuacionTotal: Double = 0.0,
    var porcentajeRegaliasDeAutor: Double = 0.0,
){
    enum class MediosDePago {
        EFECTIVO,
        QR,
        TRANSFERENCIA_BANCARIA
    }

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

}