package ar.edu.unsam.algo2

class Administrador(mailService: MailService) {
    fun ejecutarProceso(proceso: procesosAdministracion) {
        proceso.ejecutar()
        // Notificar al administrador que el proceso se ha ejecutado
    }
}

interface procesosAdministracion {
    fun ejecutar()
}

class BorrarMensajesViejos(local: Local) : procesosAdministracion {
    override fun ejecutar() {
        local.mensajes.removeAll { it.fecha < LocalDate.now().minusDays(30) && it.leido }
    }
}

class ActualizarIngredientes() : procesosAdministracion {
    override fun ejecutar() {
        // Lógica para actualizar los ingredientes
    }
}

class BorrarCuponesVencidos() : procesosAdministracion {
    override fun ejecutar() {
        // Lógica para borrar cupones vencidos
    }
}

class AgregarLocales() : procesosAdministracion {
    override fun ejecutar() {
        // Lógica para agregar nuevos locales
    }
}

