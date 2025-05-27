package ar.edu.unsam.algo2

import java.time.LocalDate

data class Mensaje(
    val fechaEmision: LocalDate = LocalDate.now(),
    val asunto: String,
    val mensaje: String,
    var leido: Boolean = false
) {
    fun marcarComoLeido() {
        leido = true
    }
}

class InboxMensajes {
    private val mensajes: MutableList<Mensaje> = mutableListOf()

    fun agregarMensaje(mensaje: Mensaje) {
        mensajes.add(mensaje)
    }

    fun obtenerMensajes(): List<Mensaje> = mensajes.toList()

    fun obtenerMensajesNoLeidos(): List<Mensaje> = mensajes.filter { !it.leido }

    //elimina mensajes leidos que superen los diasAntiguedad de antiguedad
    fun eliminarMensajesAntiguosYLeidos(diasAntiguedad: Long = 30) {
        val fechaLimite = LocalDate.now().minusDays(diasAntiguedad)
        mensajes.removeIf { it.leido && it.fechaEmision.isBefore(fechaLimite) }
    }
}

interface MailSender {
    fun sendMail(destinatario: String, asunto: String, cuerpo: String)
}

interface PublicidadSender {
    fun sendPublicidadPlato(usuario: Usuario, plato: Plato)
}