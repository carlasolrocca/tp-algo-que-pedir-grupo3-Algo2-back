package ar.edu.unsam.algo2

import ar.edu.unsam.algo2.repositorios.TipoRepositorio
import java.time.DayOfWeek
import java.time.LocalDate

abstract class Cupon(var porcentajeDescuento: Double = 0.0) : TipoRepositorio()
{
    var fechaEmision : LocalDate = LocalDate.now()
    var diasValido : Long = 7
    var yaAplicado : Boolean = false

    init {
        if(porcentajeDescuento !in 0.0..1.0){
            throw CuponException.descuentoInvalido()
        }
        porcentajeBaseValido()
    }

    //Metodo para saber si un Cupon puede ser aplicable (condiciones generales)
    fun esAplicable() : Boolean = LocalDate.now().isBefore(fechaEmision.plusDays(diasValido)) and !yaAplicado

    //Metodos que define el descuento especial que aplica cada Cupon
    abstract fun descuentoEspecial(pedido: Pedido) : Double

    //Metodo para contemplar las condiciones particulares de aplicación de cada Cupon
    open fun condicionParticular(pedido: Pedido){}

    //Devuelve el costo total del descuento
    fun calcularDescuentoTotal(pedido: Pedido): Double {
        val totalDescuento = pedido.costoTotalPedido() * porcentajeDescuento + descuentoEspecial(pedido)
        val precioFinal =  pedido.costoTotalPedido() - totalDescuento

        return if(precioFinal < 0) throw CuponException.cuponExcedido() else totalDescuento
    }

    //Aplica efectivamente el descuento
    fun aplicarCupon(pedido: Pedido) : Double{
        if(!esAplicable()) throw CuponException.cuponExpiro()
        condicionParticular(pedido)
        yaAplicado = true

        return calcularDescuentoTotal(pedido)
    }

    fun porcentajeBaseValido() : Boolean {
        if(porcentajeDescuento !in 0.0..1.0){
            throw CuponException.descuentoInvalido()
        }
        return true
    }
}

class CuponDia(porcentajeDescuento: Double, var fechaAplicable : DayOfWeek) : Cupon(porcentajeDescuento) {

    override fun descuentoEspecial(pedido: Pedido) : Double{
        val porcentajeExtra = if (pedido.tienePlatoLanzadoEl(fechaAplicable)) 0.10 else 0.05
        return pedido.costoTotalPedido() * porcentajeExtra
    }

    override fun condicionParticular(pedido: Pedido) {
        if (LocalDate.now().dayOfWeek != fechaAplicable){ throw CuponException.diaInvalido(fechaAplicable)}
    }
}

class CuponLocal(porcentajeDescuento: Double, var localesCupon : MutableSet<Local>) : Cupon(porcentajeDescuento) {

    override fun descuentoEspecial(pedido: Pedido) : Double{
        return if (pedido.esCertificado()) 1000.0 else 500.0
    }

    override fun condicionParticular(pedido: Pedido) {
        if (pedido.local !in localesCupon){ throw CuponException.localInvalido()}
    }
}

class CuponTope(porcentajeDescuento: Double, var tope : Double) : Cupon(porcentajeDescuento) {
    var porcentajeEspecial : Double = 0.0

    init {
        if(porcentajeEspecial !in 0.0..1.0){
            throw CuponException.descuentoInvalido()
        }
        porcentajeBaseValido()
    }

    override fun descuentoEspecial(pedido: Pedido) : Double{
        val valorDescuento = pedido.costoTotalPedido() * porcentajeEspecial
        return minOf(valorDescuento, tope)
    }
}