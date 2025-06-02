package ar.edu.unsam.algo2

//Interface del Command con sus implementaciones concretas
interface CommandUsuario {
    fun execute()
}

//El Receiver de este Command será el Usuario
class establecerPedido(val usuario : Usuario) : CommandUsuario {
    override fun execute() {}
}

class puntuarLocalPendiente(val usuario : Usuario, val estrategiaPuntuacion : puntuacionLocalStrategy) : CommandUsuario {
    override fun execute() {}
}

//Para que el usuario pueda agrupar los commands y realizarlas todas de una vez, se arma
// un carrito de commands que las agrupa
class carritoDeCommands{

}