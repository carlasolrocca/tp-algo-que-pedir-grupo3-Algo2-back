package ar.edu.unsam.algo2

import ar.edu.unsam.algo2.repositorios.Repositorios
import ar.edu.unsam.algo2.servicios.IExternalService
import java.time.LocalDate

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

class BorrarMensajesViejos(val locales: List<Local>) : ProcesosAdministracion {
    override var nombre: String = "Borrar Mensajes Viejos"

    override fun ejecutar() {
        locales.forEach { it.inboxMensajes.eliminarMensajesAntiguosYLeidos() }
    }
}

class ActualizarIngredientes(val servicioRepositorios: IExternalService) : ProcesosAdministracion {
    override var nombre: String = "Actualizar Ingredientes"

    override fun ejecutar() {
        servicioRepositorios.get()
    }
}

class BorrarCuponesVencidos() : ProcesosAdministracion {
    override var nombre: String = "Borrar Cupones Vencidos"

    override fun ejecutar() {
        val fechaLimite = LocalDate.now().minusDays(30)
        val cupones = Repositorios.cupon.findAll()

        val cuponesAEliminar = cupones.filter { it.noUtilizado(fechaLimite) }

        cuponesAEliminar.forEach { Repositorios.cupon.delete(it) }
    }

}

class AgregarLocales(val servicioRepositorios: IExternalService) : ProcesosAdministracion {
    override var nombre: String = "Agregar Locales"

    override fun ejecutar() {
        servicioRepositorios.get()
    }
}

