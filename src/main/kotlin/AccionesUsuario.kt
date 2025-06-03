package ar.edu.unsam.algo2

//Interface del Command con sus implementaciones concretas
interface CommandUsuario {
    fun execute()
}

//El Receiver de este Command será el Usuario
class establecerPedido(val usuario : Usuario, val pedido : Pedido) : CommandUsuario {
    override fun execute() {
        usuario.establecerPedido(pedido)
    }
}

class puntuarLocalPendiente(val usuario : Usuario, val estrategiaPuntuacion : PuntuacionLocalStrategy) : CommandUsuario {
    override fun execute() {
        var localesPendientes = usuario.localesAPuntuar.keys.toList() //Extraigo como lista los locales del Map

        localesPendientes.forEach{ local ->
            var puntaje = estrategiaPuntuacion.darPuntaje(local) //Calculo el puntaje del Strategy
            usuario.puntuarLocal(local, puntaje)                //Usuario realiza la accion de puntuar
        }
    }
}

//Para que el usuario pueda agrupar los commands y realizarlas todas de una vez, se arma
// un carrito de commands que las agrupa
class carritoDeCommands {

}