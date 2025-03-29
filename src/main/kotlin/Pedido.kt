package ar.edu.unsam.algo2

enum class EnumEstadosPedido{
    PENDIENTE,
    PREPARADO,
    ENTREGADO,
    CANCELADO
}

class Pedido(
    var cliente: Usuario = Usuario(),
    var local : Local = Local(),
    var delivery : Delivery,
    var platosDelPedido: MutableList<Plato> = mutableListOf(),
    val estadoDelPedido : EnumEstadosPedido = EnumEstadosPedido.PENDIENTE,
){
    //Creo metodo para saber si es certificado, involucra a Usuario y a Local
    //en Usuario agrego un campo para registrar la fecha de creacion de su cuenta y metodo para devolver
    //cuanto lleva registrado. No tengo metodo para puntuar local, uso la puntuacion que tiene definida Local.
    fun esCertificado(): Boolean {
        return (cliente.antiguedadEnPlataforma() >= 1) && (local.puntuacionTotal in 4.0..5.0)  //local.EsConfiable()
    }

    //Metodo para calcular valor del pedido
    fun costoTotalPedido(): Double {
        return valorVentaPlatos() + (0.10 * valorVentaPlatos()) //deberia haber un metodo en Delivery
    }

    //Metodo auxiliar para sumar todos los costos de cada plata del pedido.
    fun valorVentaPlatos(): Double {
        return platosDelPedido.sumOf { it.valorDeVenta() }
    }

    //Agregué estos métodos para verificar zona de trabajo en delivery
    fun ubicacionPedido() = local.direccion.ubicacion
    fun ubicacionCliente() = cliente.direccion.ubicacion

    //Agregué este metodo porque no tenía manera de hacer funcionar el if en delivery
    fun estaPreparado() = this.estadoDelPedido == EnumEstadosPedido.PREPARADO
}