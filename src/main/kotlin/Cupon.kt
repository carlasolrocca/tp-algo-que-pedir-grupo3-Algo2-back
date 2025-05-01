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

    fun porcentajeBaseValido() {
        if(porcentajeDescuento !in 0.0..1.0){
            throw CuponException.descuentoInvalido()
        }
    }

    //Metodo para saber si un Cupon puede ser aplicable (condiciones generales)
    fun esAplicable(pedido: Pedido) : Boolean = LocalDate.now().isBefore(fechaEmision.plusDays(diasValido)) and !yaAplicado and condicionParticular(pedido)

    //Validaciones si el cupon no se puede aplicar
    fun validarAplicacion(pedido: Pedido){
        if(!condicionParticular(pedido)) throw errorParticular()
        if(!esAplicable(pedido)) throw CuponException.cuponExpiro()
    }

    //Metodos que define el descuento especial que aplica cada Cupon
    abstract fun descuentoEspecial(pedido: Pedido) : Double

    //Metodo para contemplar las condiciones particulares de aplicación de cada Cupon
    abstract fun condicionParticular(pedido: Pedido) : Boolean
    abstract fun errorParticular() : CuponException

    //Devuelve el costo total del descuento
    fun calcularDescuentoTotal(pedido: Pedido): Double {
        val totalDescuento = pedido.costoTotalPedido() * porcentajeDescuento + descuentoEspecial(pedido)
        val precioFinal =  pedido.costoTotalPedido() - totalDescuento

        return if(precioFinal < 0) throw CuponException.cuponExcedido() else totalDescuento
    }

    //Cambia el estado a aplicado y devuelve el valor del descuento
    fun aplicarDescuentoDelCupon(pedido: Pedido) : Double{
        yaAplicado = true
        return calcularDescuentoTotal(pedido)
    }
}

class CuponDia(porcentajeDescuento: Double, var fechaAplicable : DayOfWeek) : Cupon(porcentajeDescuento) {

    override fun descuentoEspecial(pedido: Pedido) : Double{
        val porcentajeExtra = if (pedido.tienePlatoLanzadoEl(fechaAplicable)) 0.10 else 0.05
        return pedido.costoTotalPedido() * porcentajeExtra
    }

    override fun condicionParticular(pedido: Pedido) : Boolean {
        return LocalDate.now().dayOfWeek == fechaAplicable
    }

    override fun errorParticular(): CuponException = CuponException.diaInvalido(fechaAplicable)
}

class CuponLocal(porcentajeDescuento: Double, var localesCupon : MutableSet<Local>) : Cupon(porcentajeDescuento) {

    override fun descuentoEspecial(pedido: Pedido) : Double{
        return if (pedido.esCertificado()) 1000.0 else 500.0
    }

    override fun condicionParticular(pedido: Pedido) : Boolean {
        return pedido.local in localesCupon
    }

    override fun errorParticular(): CuponException = CuponException.localInvalido()
}

class CuponTope(porcentajeDescuento: Double, var tope : Double) : Cupon(porcentajeDescuento) {
    var porcentajeEspecial : Double = 0.0
    init {
        if(porcentajeEspecial !in 0.0..1.0) throw CuponException.descuentoInvalido()
        if(tope < 0) throw CuponException.topeInvalido()
        porcentajeBaseValido()
    }

    override fun condicionParticular(pedido: Pedido): Boolean = true
    override fun errorParticular(): CuponException = CuponException.descuentoInvalido()

    override fun descuentoEspecial(pedido: Pedido) : Double{
        val valorDescuento = pedido.costoTotalPedido() * porcentajeEspecial
        return minOf(valorDescuento, tope)
    }


}