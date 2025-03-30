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
        val clienteVeganoSinAntiguedad = Usuario(tipoDeUsuario = usuarioVeganoStrategy(), fechaCreacionCuenta = LocalDate.now())
        val clienteMarketineroConAntiguedad = Usuario(tipoDeUsuario = usuarioMarketingStrategy(), fechaCreacionCuenta = LocalDate.now().minusYears(1).minusDays(1))
        val clienteExquisitoConAntiguedad = Usuario(tipoDeUsuario = usuarioExquisitoStrategy(), fechaCreacionCuenta = LocalDate.now().minusYears(1).minusDays(1))

        val localVegano = Local(nombre = "LocalVegano", puntuacionTotal = 3.0)  //para pedido NO certificado
        val localNutritivoConfiable = Local(nombre = "LocalNutritivo", puntuacionTotal = 4.5)   //para pedido certificado
        val localFifiConfiable = Local(nombre = "LocalFifi", puntuacionTotal = 5.0)     //para pedido certificado

        val platoVegano = Plato(nombre = "Milanesa de soja", local = localVegano, valorBase = 8000.0)
        val platoNutritivo = Plato(nombre = "Ensalada cesar", local = localNutritivoConfiable, descripcion = "plato nutritivo y bajo en sodio", valorBase = 15000.0)
        val platoAutor = Plato(nombre = "Lomo Wellington", local = localFifiConfiable, esdeAutor = true, valorBase = 35000.0)

        val deliveryCertificado = Delivery(nombre = "Juan", tipoDeDelivery = DeliveryEsCertificado) //combinacion apta: cliente marketinero + plato nutritivo
        val deliveryCaro = Delivery(nombre = "Francisco", tipoDeDelivery = DeliveryCobraCaro)      //combinacion apta: cliente exquisito + plato autor
        val deliveryLocal = Delivery(nombre = "Pepe", tipoDeDelivery = DeliverySegunLocal(localesDeTrabajo = mutableSetOf(localVegano, localNutritivoConfiable))) //combinacion apta: trabaja con localVegano
        val deliverySeguro = Delivery(nombre = "Tomas", tipoDeDelivery = DeliveryHorarioSeguro())

        describe("Dado un pedido...") {
            it("El plato del pedido debe ser acorde a las preferencias del cliente") {}

            it("El plato debe pertenecer al local") {}

            it("El medio de pago del pedido debe coincidir con el local") {}

            it("Si modifico el medio de pago por uno aceptado por el local, deberia funcionar") {}

            it("Debe haber un delivery que acepte el pedido") {}

            it("Cambio de estado en el pedido cuando es solicitado por un Cliente") {}
        }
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