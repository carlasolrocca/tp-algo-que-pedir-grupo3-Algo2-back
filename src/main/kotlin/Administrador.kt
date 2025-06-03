package ar.edu.unsam.algo2

import ar.edu.unsam.algo2.servicios.ServicioRepositorios

class Administrador(val mailSender: MailSender) {

    fun ejecutarProcesos(procesos: List<ProcesosAdministracion>) {
        procesos.forEach { proceso ->
            proceso.ejecutar()
            enviarMailProcesoCompletado(proceso)}
    }

    fun enviarMailProcesoCompletado(proceso: ProcesosAdministracion) {
        val destinatario = "admin@aqp.com.ar"
        val asunto = "Proceso ${proceso.nombre}"
        val cuerpo = "El proceso ${proceso.nombre} se ha completado exitosamente."

        mailSender.sendMail(destinatario, asunto, cuerpo)
    }
}

interface ProcesosAdministracion {
    fun ejecutar()
    var nombre: String
}

class BorrarMensajesViejos(local: Local) : ProcesosAdministracion {
    val mensajes = local.inboxMensajes
    override var nombre: String = "Borrar Mensajes Viejos"

    override fun ejecutar() {
        mensajes.eliminarMensajesAntiguosYLeidos()
    }
}

class ActualizarIngredientes(val servicioRepositorios: ServicioRepositorios<Ingrediente>) : ProcesosAdministracion {
    override var nombre: String = "Actualizar Ingredientes"

    override fun ejecutar() {
        servicioRepositorios.actualizarRepositorio()
    }
}

class BorrarCuponesVencidos() : ProcesosAdministracion {
    override var nombre: String = "Borrrar Cupones Vencidos"

    override fun ejecutar() {
        // Lógica para borrar cupones vencidos
    }
}

class AgregarLocales() : ProcesosAdministracion {
    override var nombre: String = "Agregar Locales"

    override fun ejecutar() {
        // Lógica para agregar nuevos locales
    }
}

