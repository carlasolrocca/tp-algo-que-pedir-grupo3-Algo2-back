package ar.edu.unsam.algo2
import ar.edu.unsam.algo2.repositorios.Repositorios
import ar.edu.unsam.algo2.servicios.IngredientesAdapter
import ar.edu.unsam.algo2.servicios.LocalesAdapter
import io.kotest.core.spec.IsolationMode
import io.kotest.core.spec.style.DescribeSpec
import io.kotest.matchers.collections.shouldContain
import io.kotest.matchers.collections.shouldHaveSize
import io.kotest.matchers.collections.shouldNotContain
import io.kotest.matchers.shouldBe
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify

class AdministradorSpec : DescribeSpec ({
    isolationMode = IsolationMode.InstancePerTest

    describe("Test Administrador") {
        val mockMailSender = mockEmailSender()
        val admin = Administrador(mockMailSender)
        beforeEach {
            // Limpiar repositorio antes de cada test
            Repositorios.cupon.memoria.clear()
            Repositorios.cupon.idActual = 0
        }

        it("El administrador ejecuta cada proceso y envia mails") {
            val proceso1 = mockk<ProcesosAdministracion>(relaxed = true)
            val proceso2 = mockk<ProcesosAdministracion>(relaxed = true)
            every { proceso1.nombre } returns "Proceso 1"
            every { proceso2.nombre } returns "Proceso 2"

            admin.ejecutarProcesos(listOf(proceso1, proceso2))

            verify(exactly = 1) { proceso1.ejecutar()}
            verify(exactly = 1) { proceso2.ejecutar()}
            verify(exactly = 1) { mockMailSender.sendMail("admin@aqp.com.ar", "Proceso Proceso 1", any()) }
            verify(exactly = 1) { mockMailSender.sendMail("admin@aqp.com.ar", "Proceso Proceso 2", any()) }
        }

        it("Borrar mensajes viejos"){
            val msj1 = mockk<InboxMensajes>(relaxed = true)
            val msj2 = mockk<InboxMensajes>(relaxed = true)
            val local1 = mockk<Local>()
            val local2 = mockk<Local>()

            every { local1.inboxMensajes } returns msj1
            every { local2.inboxMensajes } returns msj2

            val proceso = BorrarMensajesViejos(listOf(local2, local1))
            proceso.ejecutar()

            verify { msj1.eliminarMensajesAntiguosYLeidos() }
            verify { msj2.eliminarMensajesAntiguosYLeidos() }
        }

        it("Actualizar ingredientes en el repositorio") {
            val servicio = mockk<IngredientesAdapter>(relaxed = true)
            val proceso = ActualizarIngredientes(servicio)

            proceso.ejecutar()
            verify { servicio.get() }
        }

        it("Agregar locales al repositorio") {
            val servicio = mockk<LocalesAdapter>(relaxed = true)
            val proceso = AgregarLocales(servicio)

            proceso.ejecutar()
            verify { servicio.get() }
        }

        it("Se borran los cupones que no se usan y son viejos") {
            val proceso = BorrarCuponesVencidos()
            val cuponVencidoNoUsado = mockk<Cupon>(relaxed = true) {
                every { noUtilizado() } returns true }
//            val cuponValidoNoUsado = mockk<Cupon>(relaxed = true) {
//                every { noUtilizado() } returns false }
//            val cuponVencidoUsado = mockk<Cupon>(relaxed = true) {
//                every { noUtilizado() } returns false }

//            Repositorios.cupon.create(cuponValidoNoUsado)
//            Repositorios.cupon.create(cuponVencidoUsado)
            Repositorios.cupon.create(cuponVencidoNoUsado)
            Repositorios.cupon.findAll() shouldHaveSize 1

            proceso.ejecutar()

            val cuponesRestantes = Repositorios.cupon.findAll()
            cuponesRestantes.size shouldBe 0
            cuponesRestantes shouldNotContain cuponVencidoNoUsado
//            cuponesRestantes shouldContain cuponValidoNoUsado
//            cuponesRestantes shouldContain cuponVencidoUsado
        }
    }
})

fun mockEmailSender(): MailSender {
    val mailSender = mockk<MailSender>(relaxed = true)
    return mailSender
}