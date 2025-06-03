package ar.edu.unsam.algo2

//Interface del Command con sus implementaciones concretas
interface CommandUsuario {
    fun execute()
}

//El Receiver de este Command será el Usuario
class EstablecerPedido(val usuario : Usuario, val pedido : Pedido) : CommandUsuario {
    override fun execute() {
        usuario.establecerPedido(pedido)
    }
}

class PuntuarLocalPendiente(val usuario : Usuario, val estrategiaPuntuacion : PuntuacionLocalStrategy) : CommandUsuario {
    override fun execute() {
        var localesPendientes = usuario.localesAPuntuar.keys.toList() //Extraigo como lista los locales del Map

        localesPendientes.forEach{ local ->
            var puntaje = estrategiaPuntuacion.darPuntaje(local) //Calculo el puntaje del Strategy
            usuario.puntuarLocal(local, puntaje)                //Usuario realiza la accion de puntuar
        }
    }
}