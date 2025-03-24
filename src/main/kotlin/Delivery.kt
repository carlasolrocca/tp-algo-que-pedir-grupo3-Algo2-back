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

    open fun aceptaPedido(pedido: Pedido): Boolean{ //para aceptar el pedido verifico preparado y el local dentro de la zona
        val aceptado = pedido.estado == preparado && zonaDeTrabajo.isInside(pedido.local.ubicacionGeografica)
        pedidoAsignado = aceptado
        return aceptado
    }
}

class DeliverySeguro(
    nombre: String,
    username: String,
    password: String,
    zonaDeTrabajo: Polygon,
    var horarioSeguro: Pair<LocalTime, LocalTime>
) :Delivery(nombre, username, password, zonaDeTrabajo){

    fun horarioEsSegruo(horarioPedido: LocalTime = LocalTime.now()): Boolean {
        return horarioPedido >= horarioSeguro.first || horarioPedido <= horarioSeguro.second
    } //verifico que horario del pedido esté dentro del rango de horario seguro, tomando horario actual por defecto

    override fun aceptaPedido(pedido: Pedido): Boolean {
        val cumpleCondicionesBase = super.aceptaPedido(pedido) //verifico si está en zona y el pedido está preparado
    }
}

