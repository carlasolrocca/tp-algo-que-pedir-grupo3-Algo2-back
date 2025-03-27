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
    var estadoDelPedido : EnumEstadosPedido
    var medioDePago : String
){
    //Creo metodo para saber si es certificado, involucra a Usuario y a Local
    //en Usuario agrego un campo para registrar la fecha de creacion de su cuenta y metodo para devolver
    //cuanto lleva registrado. No tengo metodo para puntuar local, uso la puntuacion que tiene definida Local.
    fun esCertificado(): Boolean {
        return (cliente.antiguedadEnPlataforma() >= 1) && (local.puntuacion in 4.0..5.0)  //local.EsConfiable()
    }

    //Metodo para calcular valor del pedido
    fun costoTotalPedido(): Double {
        return valorVentaPlatos() + (0.10 * valorVentaPlatos()) //deberia haber un metodo en Delivery
    }

    //Metodo auxiliar para sumar todos los costos de cada plata del pedido.
    fun valorVentaPlatos(): Double {
        return platosDelPedido.sumOf { it.valorDeVenta() }
    }

    //Metodo para cambiar a algun estado de su ciclo de vida
    fun cambiaDeEstado(estado : EnumEstadosPedido){
        estadoDelPedido = estado
    }

    //Falta validacion contra preferencia del usuario
    //Metodo para validar si el Medio de pago coincide con uno aceptado por el Local
    fun esMedioDePagoValido() : Boolean{
        return medioDePago in local.mediosDePagoAceptados //basado en el Enum que tiene
    }

}