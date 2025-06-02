package ar.edu.unsam.algo2

//quiza que cada strategy tenga el acumulado y no un dataclass,
//los datos solo existen cuando existe el objetivo

data class EstadisticasLocal(
    var ventasAcumuladas: Double = 0.0,
    var cantidadPedidosGrandes: Int = 0,
    var cantidadPlatosVeganos: Int = 0,
    var totalPedidos: Int = 0
)

interface ObjetivoAuditoria {
    fun cumpleObjetivos(estadisticas: EstadisticasLocal) : Boolean
}

class AuditoriaLocal(val local: Local){
    val estadisticas = EstadisticasLocal()
    var objetivo: ObjetivoAuditoria? = null

    fun registrarPedido(pedido: Pedido){
        estadisticas.ventasAcumuladas += pedido.costoTotalPedido()
        estadisticas.totalPedidos++

        if (pedido.platosDelPedido.size >= 3) {
            estadisticas.cantidadPedidosGrandes++
        }

        estadisticas.cantidadPlatosVeganos += pedido.platosDelPedido.count { it.esVegano() }
    }

    fun configurarObjetivo(objetivo: ObjetivoAuditoria) {
        this.objetivo = objetivo
    }

    fun cumpleObjetivos(): Boolean = objetivo?.cumpleObjetivos(estadisticas) ?: true
}

class ObjetivoVentasMinimas(val montoMinimo : Double) : ObjetivoAuditoria {
    override fun cumpleObjetivos(estadisticas: EstadisticasLocal): Boolean {
        return estadisticas.ventasAcumuladas >= montoMinimo
    }
}

class ObjetivoPedidosGrandes(val cantidadMinima: Int = 5) : ObjetivoAuditoria {
    override fun cumpleObjetivos(estadisticas: EstadisticasLocal): Boolean {
        return estadisticas.cantidadPedidosGrandes >= cantidadMinima
    }
}

class ObjetivoPlatosVeganos(val cantidadMinima: Int) : ObjetivoAuditoria {
    override fun cumpleObjetivos(estadisticas: EstadisticasLocal): Boolean {
        return estadisticas.cantidadPlatosVeganos >= cantidadMinima
    }
}

class ObjetivoCombinado(val objetivos : List<ObjetivoAuditoria>) : ObjetivoAuditoria {
    override fun cumpleObjetivos(estadisticas: EstadisticasLocal): Boolean {
        return objetivos.all { it.cumpleObjetivos(estadisticas) }
    }
}