package ar.edu.unsam.algo2

import org.uqbar.geodds.Point
import org.uqbar.geodds.Polygon
import java.time.LocalTime

interface tipoDeDelivery{
    fun aceptaPedido(pedido: Pedido): Boolean
}

class Deliveryy {
    var nombre = ""
    var username = ""
    var password = ""
    var tipoDeDelivery: tipoDeDelivery = ""

    fun zonaDeTrabajo() = Polygon(listOf(Point(0.0, 0.0), Point(0.0, 0.0), Point(0.0, 0.0)))
    fun pedidoEstaEnZonaDeTrabajo(pedido: Pedido) = zonaDeTrabajo().isInside(pedido.ubicacionPedido())
    fun entregaEstaEnZonaDeTrabajo(pedido: Pedido) = zonaDeTrabajo().isInside(pedido.ubicacionCliente())
}

