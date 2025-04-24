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

    //Metodos que se redefinen en las subclases
    abstract fun descuentoEspecial(pedido: Pedido) : Double
    open fun condicionParticular(pedido: Pedido){}

    //Devuelve el costo total del pedido luego de aplicar el cupon
    fun calcularPrecioConDescuento(pedido: Pedido): Double {
        val descuentoBase = pedido.costoTotalPedido() * (1-porcentajeDescuento)
        val totalDescuento = descuentoBase + descuentoEspecial(pedido)
        return pedido.costoTotalPedido() - totalDescuento
    }

    fun aplicarCupon(pedido: Pedido) : Double{
        if(!esAplicable()) throw CuponException.cuponVencido()
        condicionParticular(pedido)

        yaAplicado = true

        val precioFinal = calcularPrecioConDescuento(pedido)

        return if(precioFinal < 0) throw CuponException.cuponExcedido() else precioFinal
    }
}

class CuponDia(porcentajeDescuento: Double) : Cupon(porcentajeDescuento) {
    var fechaAplicable : DayOfWeek = DayOfWeek.MONDAY

    override fun descuentoEspecial(pedido: Pedido) : Double{
        val fechasPedido = pedido.platosDelPedido.map{ it.fechaLanzamiento.dayOfWeek}
        val porcentajeExtra = if (this.fechaAplicable in fechasPedido) 0.10 else 0.05
        return pedido.costoTotalPedido() * (1-porcentajeExtra)
    }

    override fun condicionParticular(pedido: Pedido) {
        if (LocalDate.now().dayOfWeek != fechaAplicable){ throw CuponException.diaInvalido(fechaAplicable)}
    }
}

class CuponLocal(porcentajeDescuento: Double) : Cupon(porcentajeDescuento) {
    var localesCupon : MutableSet<Local> = mutableSetOf()

    override fun descuentoEspecial(pedido: Pedido) : Double{
        val total : Double = if (pedido.esCertificado()) 1000.0 else 500.0
        return max(total,0.0)
    }

    override fun condicionParticular(pedido: Pedido) {
        if (pedido.local !in localesCupon){ throw CuponException.localInvalido()}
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
        val total = minOf(valor_descuento, tope)
        return max(total, 0.0)
    }
}