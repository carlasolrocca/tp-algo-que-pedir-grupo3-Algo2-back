package ar.edu.unsam.algo2

import ar.edu.unsam.algo2.repositorios.Repositorios
import java.time.LocalDate

interface PedidoObserver {
    fun onPedidoRealizado(pedido: Pedido)
}

class PublicidadObserver(val servicePublicidad : PublicidadSender) : PedidoObserver {
    override fun onPedidoRealizado(pedido: Pedido) {
        val platosDelLocal = obtenerPlatos(pedido.local)
        val platoRecomendado = buscarPreferencia(pedido.cliente, platosDelLocal)

        platoRecomendado?.let {servicePublicidad.sendPublicidadPlato(pedido.cliente, it)}
    }

    fun obtenerPlatos(local: Local): List<Plato> {
        return Repositorios.plato.search(local.nombre)
    }

    fun buscarPreferencia(usuario: Usuario, platos: List<Plato>) : Plato?{
        return platos.find {plato -> usuario.aceptaPlato(plato)}
    }
}

class AuditoriaObserver : PedidoObserver {
    private val auditoriasLocales: MutableMap<Local, AuditoriaLocal> = mutableMapOf()

    override fun onPedidoRealizado(pedido: Pedido) {
        val auditoria = auditoriasLocales.getOrPut(pedido.local) { AuditoriaLocal(pedido.local) }
        auditoria.registrarPedido(pedido)
    }

    fun configurarObjetivo(local: Local, objetivo: ObjetivoAuditoria) {
        val auditoria = auditoriasLocales.getOrPut(local) { AuditoriaLocal(local) }
        auditoria.configurarObjetivo(objetivo)
    }

    fun verificarCumplimientoObjetivos(local: Local): Boolean {
        return auditoriasLocales[local]?.cumpleObjetivos() ?: false
    }
}

class PedidoVeganoObserver : PedidoObserver {
    override fun onPedidoRealizado(pedido: Pedido) {
        if (pedidoEsVegano(pedido) && !usuarioEsVegano(pedido.cliente)) {
            combinarPreferencia(pedido.cliente)
        }
    }

    private fun pedidoEsVegano(pedido: Pedido): Boolean {
        return pedido.platosDelPedido.all { plato -> plato.esVegano() }
    }

    //Si es vegano o si es estrategia combinada con requisitos veganos, devuelve true.
    private fun usuarioEsVegano(cliente: Usuario): Boolean {
        return when (cliente.tipoDeUsuario){
            is usuarioVeganoStrategy -> true
            is usuarioCombinadoStrategy -> {
                val estrategiaCliente = cliente.tipoDeUsuario as usuarioCombinadoStrategy
                estrategiaCliente.requisitosParticulares.any { it is usuarioVeganoStrategy }
            }
            else -> false
        }
    }

    private fun combinarPreferencia(cliente: Usuario) {
        val actual = cliente.tipoDeUsuario
        val nueva = usuarioCombinadoStrategy()

        nueva.requisitosParticulares.add(actual)
        nueva.requisitosParticulares.add(usuarioCombinadoStrategy())
        cliente.tipoDeUsuario = nueva
    }

}

class MensajeCertificadoObserver : PedidoObserver {
    override fun onPedidoRealizado(pedido: Pedido) {
        if (pedido.esCertificado()){
            enviarMensaje(pedido)
        }
    }

    fun enviarMensaje(pedido: Pedido) {
        val mensaje = Mensaje(
            fechaEmision = LocalDate.now(),
            asunto = "Pedido Prioritario",
            mensaje = "Pedido certificado del cliente ${pedido.cliente.nombre} ${pedido.cliente.apellido}. " +
                    "Dar prioridad en la preparacion. "
        )
        pedido.local.inboxMensajes.agregarMensaje(mensaje)
    }
}