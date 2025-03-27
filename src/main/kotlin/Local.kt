package ar.edu.unsam.algo2

enum class EnumMediosDePago{
    EFECTIVO,
    QR,
    TRANSFERENCIA
}
data class Direccion(
    var calle: String = "Calle Falsa",
    var altura: Int = 123,
    var latitud: Double = 0.0,
    var longitud: Double = 0.0
)

class Local (){
    var direccion: Direccion = Direccion()
    var nombre : String = "Nombre del Local"
    var porcentajeRegaliasDeAutor: Double = 0.0
    var porcentajeConPlataforma: Double = 0.0
    var puntuacion: Double = 4.0,
    var mediosDePago : EnumMediosDePago = EnumMediosDePago.EFECTIVO //Tendria solo un medio de pago habilitado
}