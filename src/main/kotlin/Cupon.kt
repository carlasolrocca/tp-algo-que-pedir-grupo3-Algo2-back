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
    }

    //Metodo para saber si un Cupon puede ser aplicable (condiciones generales)
    fun esAplicable() : Boolean = LocalDate.now().isBefore(fechaEmision.plusDays(diasValido)) and !yaAplicado

    //Metodos que define el descuento especial que aplica cada Cupon
    abstract fun descuentoEspecial(pedido: Pedido) : Double

    //Metodo para contemplar las condiciones particulares de aplicación de cada Cupon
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
        val porcentajeExtra = if (pedido.tienePlatoLanzadoEl(fechaAplicable)) 0.10 else 0.05
        return pedido.costoTotalPedido() * (1-porcentajeExtra)
    }

    override fun condicionParticular(pedido: Pedido) {
        if (LocalDate.now().dayOfWeek != fechaAplicable){ throw CuponException.diaInvalido(fechaAplicable)}
    }
}

class CuponLocal(porcentajeDescuento: Double) : Cupon(porcentajeDescuento) {
    var localesCupon : MutableSet<Local> = mutableSetOf()

    override fun descuentoEspecial(pedido: Pedido) : Double{
        return if (pedido.esCertificado()) 1000.0 else 500.0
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
        return minOf(valor_descuento, tope)
    }
}