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
        val clienteVegano = Usuario(tipoDeUsuario = usuarioVeganoStrategy())
        val clienteMarketinero = Usuario(tipoDeUsuario = usuarioMarketingStrategy())

        val local1 = Local(nombre = "LocalVegano")
        val local2 = Local(nombre = "LocalNutritivo")
        val local3 = Local(nombre = "LocalFifi")

        val platoVegano = Plato(nombre = "Milanesa de soja", local = local1)
        val platoNutritivo = Plato(nombre = "Ensalada cesar", local = local2, descripcion = "plato nutritivo y bajo en sodio")
        val platoAutor = Plato(nombre = "Lomo Wellington", local = local3, esdeAutor = true)

        val delivery1 = Delivery(nombre = "Juan")
        val delivery2 = Delivery(nombre = "Francisco")


        describe("Dado un pedido..."){
            it("El plato del pedido debe ser acorde a las preferencias del cliente"){}

            it("El plato debe pertenecer al local"){}

            it("El medio de pago del pedido debe coincidir con el local"){}

            it("Si modifico el medio de pago por uno aceptado por el local, deberia funcionar"){}            }

            it("Debe haber un delivery que acepte el pedido"){}

            it("Cambio de estado en el pedido cuando es solicitado por un Cliente"){}
        }

    describe("el Pedido es certificado?"){
        it("Pedido de un usuario antiguo y un local con buena puntuacion") {
            //Arrange
            val clienteConAntiguedad = Usuario(fechaCreacionCuenta = LocalDate.now().minusYears(1).minusDays(1))
            val localConBuenaPuntuacion = Local().apply {
                puntuacionTotal = 4.0
            }
            //Act
            val pedidoATestear = Pedido(cliente = clienteConAntiguedad, local = localConBuenaPuntuacion)
            //Assert
            pedidoATestear.esCertificado() shouldBe true
        }
        it("Pedido de un usuario antiguo y un local con mala puntuacion") {
            //Arrange
            val clienteConAntiguedad = Usuario(fechaCreacionCuenta = LocalDate.now().minusYears(1).minusDays(1))
            val localConMalaPuntuacion = Local().apply {
                puntuacionTotal = 3.9
            }
            //Act
            val pedidoATestear = Pedido(cliente = clienteConAntiguedad, local = localConMalaPuntuacion)
            //Assert
            pedidoATestear.esCertificado() shouldBe false
        }
    }
})