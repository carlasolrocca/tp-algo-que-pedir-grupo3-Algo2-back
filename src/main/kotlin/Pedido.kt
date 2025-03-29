package ar.edu.unsam.algo2

enum class EnumEstadosPedido{
    PENDIENTE,
    PREPARADO,
    ENTREGADO,
    CANCELADO
}

class Pedido(
    var cliente: Usuario,
    var local : Local,
    var delivery : Delivery,
    var platosDelPedido: MutableList<Plato> = mutableListOf(),
    val estadoDelPedido : EnumEstadosPedido
){
    //Creo metodo para saber si es certificado, involucra a Usuario y a Local
    val cliente: Usuario,
    val local: Local,
    //val delivery: Delivery,
    val platosDelPedido: MutableList<Plato>,
    var estadoDelPedido: EnumEstadosPedido,
    val medioDePago : MedioDePago,
) {

    val ANTIGUEDAD_MINIMA_CLIENTE = 1
    val RANGO_PUNTUACION_LOCAL = 4.0..5.0

    //Metodo para saber si es certificado, involucra a Usuario y a Local
    //en Usuario agrego un campo para registrar la fecha de creacion de su cuenta y metodo para devolver
    //cuanto lleva registrado.
    fun esCertificado(): Boolean = validarAntiguedadCliente() && validarPuntuacionLocal()


    //Auxiliares para esCertificado()
    fun validarAntiguedadCliente(): Boolean {
        if (cliente.antiguedadEnPlataforma() < ANTIGUEDAD_MINIMA_CLIENTE) {
            throw PedidoException.AntiguedadCliente()
        }
        return true //no encontre forma de resolverlo que sea mejor pero no creo que el return true este bien
    }

    fun validarPuntuacionLocal(): Boolean {
        if(local.puntuacionTotal !in RANGO_PUNTUACION_LOCAL){
            throw PedidoException.LocalNoConfiable()
        }
        return true
    }

    //Metodo para calcular valor del pedido
    fun costoTotalPedido(): Double {
        val costoTotal = valorVentaPlatos() + (0.10 * valorVentaPlatos()) //deberia haber un metodo en Delivery

        if (medioDePago != MedioDePago.EFECTIVO) {
            return 1.05 * costoTotal
        } else {
            return costoTotal
        }
    }

    //Metodo auxiliar para sumar todos los costos de cada plata del pedido.
    fun valorVentaPlatos(): Double {
        return platosDelPedido.sumOf { it.valorDeVenta() }
    }

    //Metodo para cambiar a algun estado de su ciclo de vida
    fun cambiaDeEstado(estado: EnumEstadosPedido) {
        estadoDelPedido = estado
    }

    //Metodo para habilitar la posibilidad de cambiar el metodo de pago por uno correcto. Usa la validacion
    fun cambiarMedioDePago(medio: String) {
        if (esMedioDePagoValido(medio)) {
            medioDePago = medio
        }
    }

    //Auxiliar para saber si el Medio de pago coincide con uno aceptado por el Local
    fun esMedioDePagoValido(medio: String): Boolean {
        return medio in TODO() //if(medioIngresado not in local.mediosDePagoAceptados) throw Blalala
    }

    //Falta validacion contra preferencia del usuario

    //Agregué estos métodos para verificar zona de trabajo en delivery
    fun ubicacionPedido() = local.direccion.ubicacion
    fun ubicacionCliente() = cliente.direccion.ubicacion

    //Agregué este metodo porque no tenía manera de hacer funcionar el if en delivery
    fun estaPreparado() = this.estadoDelPedido == EnumEstadosPedido.PREPARADO
}