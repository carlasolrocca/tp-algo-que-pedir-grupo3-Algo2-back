package ar.edu.unsam.algo2

import java.time.DayOfWeek
import java.time.LocalDate
import java.time.LocalDateTime
import kotlin.math.min

open class Cupon()
{
    var fechaEmision : LocalDate = LocalDate.now()
    var diasValido : Long = 7
    var porcentajeDescuento: Double = 0.0
    var yaAplicado : Boolean = false

    init {
        if(porcentajeDescuento !in 0.0..1.0){
            throw CuponException.descuentoInvalido()
        }
    }

    fun esAplicable() : Boolean = LocalDate.now().isBefore(fechaEmision.plusDays(diasValido))

    //Devuelve el costo total del pedido luego de aplicar el cupon
    open fun aplicarCupon(pedido: Pedido) : Double{
        yaAplicado = true
        return pedido.costoTotalPedido() * (1-porcentajeDescuento)
    }

}

class CuponEspecialDia() : Cupon() {
    var fechaAplicable : DayOfWeek = DayOfWeek.MONDAY

    fun porcentajeEspecial(pedido: Pedido) : Double{
        var fechasPedido = pedido.platosDelPedido.map({x -> x.fechaLanzamiento.dayOfWeek})
        if (this.fechaAplicable in fechasPedido){
           return 0.10
        }
        return 0.05
    }

    fun descuentoTotal(pedido: Pedido) : Double = (porcentajeDescuento * porcentajeEspecial(pedido))/100

    override fun aplicarCupon(pedido: Pedido): Double {
        if(LocalDate.now().dayOfWeek == fechaAplicable){
            yaAplicado = true
            return pedido.costoTotalPedido() * (1-descuentoTotal(pedido))
        }
        else throw CuponException.diaInvalido(fechaAplicable)
    }
}

class CuponEspecialLocal() : Cupon() {
    var localesCupon : MutableSet<Local> = mutableSetOf()

    fun descuentoEspecial(pedido: Pedido) : Double{
        if (pedido.local in localesCupon){
            return 1000.0
        }
        return 500.0
    }

    override fun aplicarCupon(pedido: Pedido): Double {
        yaAplicado = true
        return min((pedido.costoTotalPedido() * (1- porcentajeDescuento) - descuentoEspecial(pedido)), 0.0)
    }
}
/*
class CuponEspecialTope() : Cupon() {
    var porcentajeEspecial : Double = 0.0
    var tope : Double = 0.0


    override fun aplicarCupon(pedido: Pedido): Double {

    }

}

 */