package ar.edu.unsam.algo2

enum class EnumEstadosPedido{
    PENDIENTE,
    PREPARADO,
    ENTREGADO,
    CANCELADO
}

class Pedido(
    val cliente: Usuario,
    val local : Local,
    val delivery : Delivery,
    val platosDelPedido: MutableList<Plato> = mutableListOf(),
    var estadoDelPedido : EnumEstadosPedido,
    var medioDePago : String
){
    val antiguedadadMinimaCliente = 1
    val rangoPuntuacionLocal = 4.0 .. 5.0

    //Metodo para saber si es certificado, involucra a Usuario y a Local
    //en Usuario agrego un campo para registrar la fecha de creacion de su cuenta y metodo para devolver
    //cuanto lleva registrado. No tengo metodo para puntuar local, uso la puntuacion que tiene definida Local.
    fun esCertificado(): Boolean {
        if(!validarAntiguedadCliente()){
            throw PedidoException.AntiguedadCliente()
        }
        if(!validarPuntuacionLocal()){
            throw PedidoException.LocalNoConfiable()
        }
        return true
    }

    //Auxiliares para esCertificado()
    fun validarAntiguedadCliente() : Boolean {
        return cliente.antiguedadEnPlataforma() >= antiguedadadMinimaCliente
    }
    fun validarPuntuacionLocal() : Boolean{
        return local.puntuacion in rangoPuntuacionLocal //local.EsConfiable()
    }

    //Metodo para calcular valor del pedido
    fun costoTotalPedido(): Double {
        val costoTotal = valorVentaPlatos() + (0.10 * valorVentaPlatos()) //deberia haber un metodo en Delivery

        if(medioDePago != "EFECTIVO"){  //es correcta esta validacion?
            return 1.05 * costoTotal
        }else{
            return costoTotal
        }
    }

    //Auxiliar para sumar todos los costos de cada plata del pedido.
    fun valorVentaPlatos(): Double {
        return platosDelPedido.sumOf { it.valorDeVenta() }
    }

    //Metodo para cambiar a algun estado de su ciclo de vida
    fun cambiaDeEstado(estado : EnumEstadosPedido){
        estadoDelPedido = estado
    }

    //Metodo para habilitar la posibilidad de cambiar el metodo de pago por uno correcto. Usa la validacion
    fun cambiarMedioDePago(medio : String){
        if(esMedioDePagoValido(medio)){
            medioDePago = medio
        }
    }
    //Auxiliar para saber si el Medio de pago coincide con uno aceptado por el Local
    fun esMedioDePagoValido(medio: String) : Boolean{
        return medio in TODO() //local.mediosDePagoAceptados, basado en el Enum que tiene
    }

    //Falta validacion contra preferencia del usuario
}