package ar.edu.unsam.algo2

class Administrador(val mailSender: MailSender) {

    fun ejecutarProcesos(procesos: List<procesosAdministracion>) {
        procesos.forEach { proceso ->
            proceso.ejecutar()
            enviarMailProcesoCompletado(proceso)}
    }

    fun enviarMailProcesoCompletado(proceso: procesosAdministracion) {
        val destinatario = "admin@aqp.com.ar"
        val asunto = "Proceso ${proceso.nombre}"
        val cuerpo = "El proceso ${proceso.nombre} se ha completado exitosamente."

        mailSender.sendMail(destinatario, asunto, cuerpo)
    }
}

interface procesosAdministracion {
    fun ejecutar()
    var nombre: String
}

class BorrarMensajesViejos(local: Local) : procesosAdministracion {
    val mensajes = local.inboxMensajes
    override var nombre: String = "Borrar Mensajes Viejos"

    override fun ejecutar() {
        mensajes.eliminarMensajesAntiguosYLeidos()
    }
}

class ActualizarIngredientes() : procesosAdministracion {
    override var nombre: String = "Actualizar Ingredientes"

    override fun ejecutar() {
        // Lógica para actualizar los ingredientes
    }
}

class BorrarCuponesVencidos() : procesosAdministracion {
    override var nombre: String = "Borrrar Cupones Vencidos"

    override fun ejecutar() {
        // Lógica para borrar cupones vencidos
    }
}

class AgregarLocales() : procesosAdministracion {
    override var nombre: String = "Agregar Locales"

    override fun ejecutar() {
        // Lógica para agregar nuevos locales
    }
}

