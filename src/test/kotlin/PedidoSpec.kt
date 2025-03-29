package ar.edu.unsam.algo2

import io.kotest.assertions.throwables.shouldThrow
import io.kotest.core.spec.IsolationMode
import io.kotest.core.spec.style.DescribeSpec
import io.kotest.matchers.shouldBe
import org.uqbar.geodds.Point
import org.uqbar.geodds.Polygon
import java.time.LocalDate

class PedidoSpec : DescribeSpec({
    isolationMode = IsolationMode.InstancePerTest

    describe("Tests pedidos") {
        describe("Dado un pedido..."){
            it("El plato del pedido debe ser acorde a las preferencias del cliente"){}

            it("El plato debe pertenecer al local"){}

            it("El medio de pago del pedido debe coincidir con el local"){}

            it("Si modifico el medio de pago por uno aceptado por el local, deberia funcionar"){}            }

            it("Debe haber un delivery que acepte el pedido"){}

            it("Cambio de estado en el pedido cuando es solicitado por un Cliente"){}
        }

        describe("el Pedido es certificado?"){
            it("Compruebo antiguedad del Cliente y si el local es confiable") {
                //Arrange
                val cliente = Usuario("Juan", "Perez", "juan perez", "123", LocalDate.of(1999, 5, 24))
                val local = Local().apply {
                    mediosDePago.add(MedioDePago.QR)
                }
                //val delivery = Delivery("Tomas", "tomasdelivery", "123", Polygon(listOf(Point(2, 6), Point(6, 9), Point(9, 6))))
                val plato1 = Plato(local, PrecioPlatoComun)
                val plato2 = Plato(local, PrecioPlatoComun)
                val pedidoATestear = Pedido(cliente, local, delivery, mutableListOf(plato1, plato2), EnumEstadosPedido.PENDIENTE, medioDePago = MedioDePago.QR)
                //Act
                //Assert
                shouldThrow<PedidoException> {pedidoATestear.esCertificado()}
            }
        }
    }
})