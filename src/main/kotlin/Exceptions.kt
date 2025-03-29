package ar.edu.unsam.algo2

// Se usa sealed class para agrupar las excepciones del usuario. ninguna clase fuera de las definidas dentro del sealed class pueden heredar de ella.
// es correcto este uso de sealed class?
sealed class UsuarioException(mensaje: String) : Exception(mensaje) {
    class IngredienteProhibido(val ingrediente: Ingrediente) :
        UsuarioException("El ingrediente ${ingrediente.nombre} está en la lista de prohibidos")

    class IngredientePreferido(val ingrediente: Ingrediente) :
        UsuarioException("El ingrediente ${ingrediente.nombre} está en la lista de preferidos")
}

sealed class PedidoException(mensaje: String) : Exception(mensaje){
    class AntiguedadCliente : PedidoException("El cliente no cumple con la antiguedad minima en la plataforma.")
    class LocalNoConfiable : PedidoException("El local no cuenta con una puntuación que lo haga confiable.")
    class MedioDePagoInvalido : PedidoException("El medio de pago ingresado es invalido.")
}

sealed class DeliveryException(mensaje: String) : Exception(mensaje) {
    class localFueraDeZonaDeTrabajo() : DeliveryException("El local se encuentra fuera de la zona de trabajo")
    class pedidoNoEstaPreparado() : DeliveryException("El pedido no se encuentra preparado")
    class entregaFueraDeZonaDeTrabajo() : DeliveryException("La entrega se encuentra fuera de la zona de trabajo")
    class zonaNoFormaPoligono() : DeliveryException("La zona tiene menos de 3 puntos")
}