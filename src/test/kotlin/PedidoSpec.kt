package ar.edu.unsam.algo2

import io.kotest.core.spec.style.DescribeSpec
import io.kotest.matchers.shouldBe
import org.uqbar.geodds.Point
import org.uqbar.geodds.Polygon
import java.time.LocalDate

class PedidoSpec : DescribeSpec({
    describe("Tests pedidos") {
        it("Compruebo que un pedido sea certificado"){
            //Arrange
            val cliente = Usuario("Juan", "Perez", "juan perez", "123", LocalDate.of(1999, 5, 24))
            val local = Local()
            val delivery = Delivery("Tomas", "tomasdelivery", "123", Polygon(listOf(Point(2,6), Point(6, 9), Point(9, 6))))
            val plato1 = Plato(local, PrecioPlatoComun)
            val plato2 = Plato(local, PrecioPlatoComun)
            val pedidoATestear = Pedido(cliente, local, delivery, mutableListOf(plato1, plato2), EnumEstadosPedido.PENDIENTE, medioDePago = "QR")
            //Act
            val respuesta = pedidoATestear.esCertificado()
            //Assert
            respuesta shouldBe true
        }
    }
})