package ar.edu.unsam.algo2
import io.kotest.core.spec.IsolationMode
import io.kotest.core.spec.style.DescribeSpec
import io.mockk.mockk

//class AdministradorSpec : DescribeSpec ({
//    isolationMode = IsolationMode.InstancePerTest
//
//    describe("Test Administrador") {
//        val mockMailSender = mockEmailSender()
//        val administrador = Administrador(mockMailSender)
//
//        val mockRepoIngredientes = mockRepositorio()
//
//        it("Borrar mensajes viejos"){
//            TODO
//        }
//    }
//})

fun mockEmailSender(): MailSender {
    val mailSender = mockk<MailSender>(relaxed = true)
    return mailSender
}