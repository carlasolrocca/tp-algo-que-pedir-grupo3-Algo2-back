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
        //Clientes
        val clienteVeganoSinAntiguedad = Usuario(tipoDeUsuario = usuarioVeganoStrategy(), fechaCreacionCuenta = LocalDate.now())
        val clienteMarketineroConAntiguedad = Usuario(tipoDeUsuario = usuarioMarketingStrategy(), fechaCreacionCuenta = LocalDate.now().minusYears(1).minusDays(1))
        val clienteExquisito = Usuario(tipoDeUsuario = usuarioExquisitoStrategy())
        val clienteConservador = Usuario(tipoDeUsuario = usuarioConservadorStrategy()) //(falta ingredientes preferidos)
        val clienteFiel = Usuario(tipoDeUsuario = usuarioFielStrategy())
        val clienteImpaciente = Usuario(tipoDeUsuario = usuarioImpacienteStrategy())

        //Ingredientes
        val soja = Ingrediente(nombre = "soja", origenAnimal = false, grupoAlimenticio = EnumGrupoAlimenticio.PROTEINAS, costoMercado = 5000.0)
        val ajo = Ingrediente(nombre = "ajo", origenAnimal = false, grupoAlimenticio = EnumGrupoAlimenticio.FRUTAS_Y_VERDURAS, costoMercado = 800.0)
        val pollo = Ingrediente(nombre = "pollo", origenAnimal = true, grupoAlimenticio = EnumGrupoAlimenticio.PROTEINAS, costoMercado = 6000.0)
        val lechuga = Ingrediente(nombre = "lechuga", origenAnimal = false, grupoAlimenticio = EnumGrupoAlimenticio.FRUTAS_Y_VERDURAS, costoMercado = 3000.0)
        val lomo = Ingrediente(nombre = "lomo", origenAnimal = true, grupoAlimenticio = EnumGrupoAlimenticio.PROTEINAS, costoMercado = 30000.0)
        val champignon = Ingrediente(nombre = "champignon", origenAnimal = false, grupoAlimenticio = EnumGrupoAlimenticio.FRUTAS_Y_VERDURAS, costoMercado = 5000.0)

        //Locales
        val localVeganoNoConfiable = Local(nombre = "LocalVegano", puntuacionTotal = 3.0)  //para pedido NO certificado
        val localNutritivoConfiable = Local(nombre = "LocalNutritivo", puntuacionTotal = 4.5)   //para pedido certificado
        val localFifiConfiable = Local(nombre = "LocalFifi", puntuacionTotal = 5.0)     //para pedido certificado

        //Platos
        val platoVegano = Plato(nombre = "Milanesa de soja", local = localVeganoNoConfiable, valorBase = 1000.0)
            .apply{
                agregarIngrediente(soja)
                agregarIngrediente(ajo)
            }
        val platoNutritivo = Plato(nombre = "Ensalada cesar", local = localNutritivoConfiable, descripcion = "plato nutritivo y bajo en sodio", valorBase = 3000.0)
            .apply{
                agregarIngrediente(lechuga)
                agregarIngrediente(pollo)
            }
        val platoAutor = Plato(nombre = "Lomo Wellington", local = localFifiConfiable, esdeAutor = true, valorBase = 4000.0)
            .apply{
                agregarIngrediente(lomo)
                agregarIngrediente(champignon)
            }

        //Delivery
        val deliveryCertificado = Delivery(nombre = "Juan", tipoDeDelivery = DeliveryEsCertificado) //combinacion apta: cliente marketinero + plato nutritivo
        val deliveryCaro = Delivery(nombre = "Francisco", tipoDeDelivery = DeliveryCobraCaro)      //combinacion apta: cliente exquisito + plato autor
        val deliveryLocal = Delivery(nombre = "Pepe", tipoDeDelivery = DeliverySegunLocal(localesDeTrabajo = mutableSetOf(localVeganoNoConfiable, localNutritivoConfiable))) //combinacion apta: trabaja con localVegano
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