package ar.edu.unsam.algo2

class Local(
    val nombre: String,
    val direccion: Direccion,
    val porcentajeSobreCadaPlato: Double,
    var aPuntuar: Boolean
){
    enum class MediosDePago {
        EFECTIVO,
        QR,
        TRANSFERENCIA_BANCARIA
    }

    // val puntuacionUsuarios = mutableSetOf()

    fun suPuntuacion (puntaje: Double) {

        //guardar la puntuacion en la lista, verificar que vaya de 1 a 5
    }

    fun calcularPromedioPuntuacion(): Double {

        //sumar todas las puntuaciones dentro de la lista, dividir por el total y retornar el porcentaje
    }

}