package ar.edu.unsam.algo2

import ar.edu.unsam.algo2.repositorios.Repositorios
import ar.edu.unsam.algo2.servicios.IngredientesAdapter
import ar.edu.unsam.algo2.servicios.LocalesAdapter

class Administrador(val mailSender: MailSender) {
    val procesos = mutableListOf<ProcesosAdministracion>()

    fun agregarProceso(proceso: ProcesosAdministracion) = procesos.add(proceso)
    fun borrarProceso(proceso: ProcesosAdministracion) = procesos.remove(proceso)

    fun ejecutarProcesos() {
        procesos.forEach { proceso ->
            proceso.ejecutar()
            enviarMailProcesoCompletado(proceso)}
    }

    fun enviarMailProcesoCompletado(proceso: ProcesosAdministracion) {
        val mail = Mail(
            "proceso@mail.com",
            "admin@aqp.com.ar",
            "Se realizó el proceso ${proceso.nombre}",
            "Se realizó el proceso ${proceso.nombre}")

        mailSender.sendMail(mail)
    }
}

interface ProcesosAdministracion {
    fun ejecutar()
    var nombre: String
}

class BorrarMensajesViejos(val locales: List<Local>) : ProcesosAdministracion {
    override var nombre: String = "Borrar Mensajes Viejos"

    override fun ejecutar() {
        locales.forEach { it.inboxMensajes.eliminarMensajesAntiguosYLeidos() }
    }
}

class ActualizarIngredientes(val servicioRepositorios: IngredientesAdapter) : ProcesosAdministracion {
    override var nombre: String = "Actualizar Ingredientes"

    override fun ejecutar() {
        servicioRepositorios.get()
    }
}

class BorrarCuponesVencidos() : ProcesosAdministracion {
    override var nombre: String = "Borrar Cupones Vencidos"

    override fun ejecutar() {
        val cupones = Repositorios.cupon.findAll()

        val cuponesAEliminar = cupones.filter { it.noUtilizado() }

        cuponesAEliminar.forEach { Repositorios.cupon.delete(it) }
    }

}

class AgregarLocales(val servicioRepositorios: LocalesAdapter) : ProcesosAdministracion {
    override var nombre: String = "Agregar Locales"

    override fun ejecutar() {
        servicioRepositorios.get()
    }
}

