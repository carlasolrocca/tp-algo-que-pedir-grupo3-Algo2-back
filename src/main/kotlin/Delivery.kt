package ar.edu.unsam.algo2

import org.uqbar.geodds.Polygon

abstract class Delivery {
    var nombre: String = ""
    var username: String = ""
    var password: String = ""
    var zonaDeTrabajo: Polygon = Polygon() //tengo que asignar al menos 3 puntos una vez lo instancio
    var pedidoAsignado: Boolean = false

    fun aceptaPedido(pedido: Pedido){ //para aceptar el pedido verifico preparado y el local dentro de la zona
        if (pedido.estado == preparado && zonaDeTrabajo.isInside(pedido.local.ubicacionGeografica)){
            pedidoAsignado = true
        }
    }
}

