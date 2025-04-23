package ar.edu.unsam.algo2

import java.time.DayOfWeek
import java.time.LocalDate
import kotlin.math.max

abstract class Cupon(var porcentajeDescuento: Double = 0.0)
{
    var fechaEmision : LocalDate = LocalDate.now()
    var diasValido : Long = 7
    var yaAplicado : Boolean = false

    init {
        if(porcentajeDescuento !in 0.0..1.0){
            throw CuponException.descuentoInvalido()
        }
    }

    fun esAplicable() : Boolean = LocalDate.now().isBefore(fechaEmision.plusDays(diasValido)) and !yaAplicado

    abstract fun descuentoEspecial(pedido: Pedido) : Double

    //Devuelve el costo total del pedido luego de aplicar el cupon
    open fun aplicarCupon(pedido: Pedido) : Double{
        if(!esAplicable()) throw CuponException.cuponVencido()
        yaAplicado = true
        return pedido.costoTotalPedido() * (1-porcentajeDescuento)
    }

}

class CuponDia(porcentajeDescuento: Double) : Cupon(porcentajeDescuento) {
    var fechaAplicable : DayOfWeek = DayOfWeek.MONDAY

    override fun descuentoEspecial(pedido: Pedido) : Double{
        val fechasPedido = pedido.platosDelPedido.map({x -> x.fechaLanzamiento.dayOfWeek})
        if (this.fechaAplicable in fechasPedido){
           return 0.10
        }
        return 0.05
    }

    override fun aplicarCupon(pedido: Pedido): Double {
        if(LocalDate.now().dayOfWeek == fechaAplicable){
            return super.aplicarCupon(pedido) * (1-descuentoEspecial(pedido))
        }
        else throw CuponException.diaInvalido(fechaAplicable)
    }
}

class CuponLocal(porcentajeDescuento: Double) : Cupon(porcentajeDescuento) {
    var localesCupon : MutableSet<Local> = mutableSetOf()

    override fun descuentoEspecial(pedido: Pedido) : Double{
        if (pedido.local in localesCupon){
            return 1000.0
        }
        return 500.0
    }

    override fun aplicarCupon(pedido: Pedido): Double {
        val total : Double = super.aplicarCupon(pedido) - descuentoEspecial(pedido)
        return max(total, 0.0)
    }
}


class CuponTope(porcentajeDescuento: Double) : Cupon(porcentajeDescuento) {
    var porcentajeEspecial : Double = 0.0
    var tope : Double = 0.0

    init {
        if(porcentajeEspecial !in 0.0..1.0){
            throw CuponException.descuentoInvalido()
        }
    }

    override fun descuentoEspecial(pedido: Pedido) : Double{
        val valor_descuento = pedido.costoTotalPedido() * porcentajeEspecial
        return if(valor_descuento < tope) valor_descuento else tope
    }

    override fun aplicarCupon(pedido: Pedido): Double {
        val total : Double = super.aplicarCupon(pedido) - descuentoEspecial(pedido)
        return max(total, 0.0)
    }

}