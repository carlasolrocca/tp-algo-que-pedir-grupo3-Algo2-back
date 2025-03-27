package ar.edu.unsam.algo2

import io.kotest.core.spec.style.DescribeSpec
import io.kotest.matchers.shouldBe
import java.time.LocalDate

class PedidoSpec : DescribeSpec({
    describe("Tests pedidos") {
        it("Compruebo que un pedido sea certificado"){
            //Arrange
            val cliente = Usuario("Juan", "Perez", "juanperez", "123", LocalDate.of(1999, 5, 24))
            val local = Local()
            val delivery = Delivery("Tomas", "tomasdelivery", "123")
            val plato1 = Plato(local, PrecioPlatoComun)
            val pedidoATestear = Pedido(cliente, local, delivery, mutableListOf( TODO() ))
            //Act
            val respuesta = pedidoATestear.esCertificado()
            //Assert
            respuesta shouldBe true
        }
    }
})