package ar.edu.unsam.algo2

import org.uqbar.geodds.Point
import org.uqbar.geodds.Polygon
import java.time.LocalTime

class Delivery() {
    var nombre: String = ""
    var username: String = ""
    var password: String = ""
    var zonaDeTrabajo: Polygon = Polygon(listOf(Point(2, 6), Point(3, 8), Point(7, 9))) //tengo que asignar al menos 3 puntos una vez lo instancio
    var pedidoAsignado: Boolean = false

    // metodos para ver si el pedido está en zona de trabajo y si está preparado
    fun pedidoEstaEnZonaDeTrabajo(pedido: Pedido) = zonaDeTrabajo.isInside(pedido.local.ubicacionGeografica)
    fun pedidoEstaPreparado(pedido: Pedido) = pedido.estadoDelPedido == preparado

    //delivery verifica si se cumplen condiciones para aceptar pedido
    open fun aceptaPedido(pedido: Pedido): Boolean {
        pedidoAsignado = pedidoEstaPreparado(pedido) && pedidoEstaEnZonaDeTrabajo(pedido)
        return pedidoAsignado
    }

    fun zonaDeTrabajo(){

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

    fun pedidoEsCaro(pedido: Pedido) = pedido.costoTotalPedido() > 30000 //verifica si el pedido tiene un costo superior a 30000

    override fun aceptaPedido(pedido: Pedido): Boolean {
        pedidoAsignado = super.aceptaPedido(pedido) && pedidoEsCaro(pedido) //si se cumplen ambas condiciones se acepta el pedido
        return pedidoAsignado
    }
}

class DeliverySegunLocal(
    nombre: String,
    username: String,
    password: String,
    zonaDeTrabajo: Polygon,
    var localesDeTrabajo : MutableSet<Local> = mutableSetOf()
) : Delivery(nombre, username, password, zonaDeTrabajo){

    fun localEstaEnSet(local: Local) = localesDeTrabajo.contains(local) //verifica si el local está en el set del delivery
    fun seAceptaLocalDePedido(pedido: Pedido) = localEstaEnSet(pedido.local) //verifica si se puede aceptar el local del pedido

    override fun aceptaPedido(pedido: Pedido): Boolean {
        pedidoAsignado = super.aceptaPedido(pedido) && seAceptaLocalDePedido(pedido) //si se cumplen ambas condiciones se acepta pedido
        return pedidoAsignado
    }
}

class DeliveryCertificado(
    nombre: String,
    username: String,
    password: String,
    zonaDeTrabajo: Polygon,
) : Delivery(nombre, username, password, zonaDeTrabajo){

    override fun aceptaPedido(pedido: Pedido): Boolean {
        pedidoAsignado = super.aceptaPedido(pedido) && pedido.esCertificado()
        return pedidoAsignado
    }
}

