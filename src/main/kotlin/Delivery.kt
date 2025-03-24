package ar.edu.unsam.algo2

import org.uqbar.geodds.Polygon
import java.time.LocalTime

abstract class Delivery(
    var nombre: String,
    var username: String,
    var password: String,
    var zonaDeTrabajo: Polygon, //tengo que asignar al menos 3 puntos una vez lo instancio
) {
    var pedidoAsignado: Boolean = false

    // metodos para ver si el pedido está en zona de trabajo y si está preparado
    fun pedidoEstaEnZonaDeTrabajo(pedido: Pedido) = zonaDeTrabajo.isInside(pedido.local.ubicacionGeografica)
    fun pedidoEstaPreparado(pedido: Pedido) = pedido.estado == preparado

    //delivery verifica si se cumplen condiciones para aceptar pedido
    open fun aceptaPedido(pedido: Pedido): Boolean {
        pedidoAsignado = pedidoEstaPreparado(pedido) && pedidoEstaEnZonaDeTrabajo(pedido)
        return pedidoAsignado
    }
}

class DeliverySeguro(
    nombre: String,
    username: String,
    password: String,
    zonaDeTrabajo: Polygon,
    var horarioSeguro: Pair<LocalTime, LocalTime>
) :Delivery(nombre, username, password, zonaDeTrabajo){

    //verifico que horario del pedido esté dentro del rango de horario seguro, tomando horario actual por defecto
    fun horarioEsSeguro(horarioPedido: LocalTime = LocalTime.now()): Boolean {
        return horarioPedido >= horarioSeguro.first || horarioPedido <= horarioSeguro.second
    }
    //acepto pedido si cumple condiciones base y el horario es seguro
    override fun aceptaPedido(pedido: Pedido): Boolean {
        pedidoAsignado = super.aceptaPedido(pedido) && horarioEsSeguro()
        return pedidoAsignado
    }
}

class DeliveryCaro(
    nombre: String,
    username: String,
    password: String,
    zonaDeTrabajo: Polygon,
) : Delivery(nombre, username, password, zonaDeTrabajo){

    fun pedidoEsCaro(pedido: Pedido) = pedido.costo > 30000

    override fun aceptaPedido(pedido: Pedido): Boolean {
        pedidoAsignado = super.aceptaPedido(pedido) && pedidoEsCaro(pedido)
        return pedidoAsignado
    }
}

