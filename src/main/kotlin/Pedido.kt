package ar.edu.unsam.algo2

enum class EnumEstadosPedido{
    PENDIENTE,
    PREPARADO,
    ENTREGADO,
    CANCELADO
}

class Pedido(
    var cliente: Usuario,
    var local : Local,
    var delivery : Delivery,
    var platosDelPedido: MutableList<Plato> = mutableListOf(),
    val estadoDelPedido : EnumEstadosPedido
){
    //Creo metodo para saber si es certificado, involucra a Usuario y a Local
    //en Usuario agrego un campo para registrar la fecha de creacion de su cuenta y metodo para devolver
    //cuanto lleva registrado. No tengo metodo para puntuar local, uso la puntuacion que tiene definida Local.
    fun esPedidoCertificado(): Boolean{
        return (cliente.antiguedadEnPlataforma() >= 1) && (local.puntuacion in 4.0..5.0)
    }


}