package ar.edu.unsam.algo2

import ar.edu.unsam.algo2.repositorios.Repositorios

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
        //aceptaplato, no ingredientepreferido
        return platos.find {plato -> plato.listaDeIngredientes.any {usuario.esIngredientePreferido(it)}}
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