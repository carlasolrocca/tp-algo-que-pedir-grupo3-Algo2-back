package ar.edu.unsam.algo2

import io.kotest.assertions.throwables.shouldThrow
import io.kotest.core.spec.IsolationMode
import io.kotest.core.spec.style.DescribeSpec
import io.kotest.matchers.collections.shouldContain
import io.kotest.matchers.collections.shouldContainAll
import io.kotest.matchers.shouldBe
import org.uqbar.geodds.Point
import org.uqbar.geodds.Polygon
import java.time.LocalDate
import java.time.LocalTime

class PedidoSpec : DescribeSpec({
    isolationMode = IsolationMode.InstancePerTest

    describe("Tests pedidos") {
        //Clientes: OK
        val clienteVeganoSinAntiguedad = Usuario(tipoDeUsuario = usuarioVeganoStrategy(), fechaCreacionCuenta = LocalDate.now())
        val clienteMarketineroConAntiguedad = Usuario(tipoDeUsuario = usuarioMarketingStrategy(), fechaCreacionCuenta = LocalDate.now().minusYears(1).minusDays(1))
        val clienteExquisito = Usuario(tipoDeUsuario = usuarioExquisitoStrategy())
        val clienteConservador = Usuario(tipoDeUsuario = usuarioConservadorStrategy()) //Agrego Ingredientes preferidos al final
        val clienteFiel = Usuario(tipoDeUsuario = usuarioFielStrategy())               //Agrego Local preferido al final
        val clienteImpaciente = Usuario(tipoDeUsuario = usuarioImpacienteStrategy(), direccion = Direccion(ubicacion = Point(20.0, 50.0), calle = "Calle falsa", altura = 1234), distanciaMaximaCercana = 8000.0) //Agrego Direccion y distanciaMaximaCercana

        //Ingredientes: OK
        val soja = Ingrediente(nombre = "Soja", origenAnimal = false, grupoAlimenticio = EnumGrupoAlimenticio.PROTEINAS, costoMercado = 5000.0)
        val ajo = Ingrediente(nombre = "Ajo", origenAnimal = false, grupoAlimenticio = EnumGrupoAlimenticio.FRUTAS_Y_VERDURAS, costoMercado = 800.0)
        val pollo = Ingrediente(nombre = "Pollo", origenAnimal = true, grupoAlimenticio = EnumGrupoAlimenticio.PROTEINAS, costoMercado = 6000.0)
        val lechuga = Ingrediente(nombre = "Lechuga", origenAnimal = false, grupoAlimenticio = EnumGrupoAlimenticio.FRUTAS_Y_VERDURAS, costoMercado = 3000.0)
        val lomo = Ingrediente(nombre = "Lomo", origenAnimal = true, grupoAlimenticio = EnumGrupoAlimenticio.PROTEINAS, costoMercado = 20000.0)
        val champignon = Ingrediente(nombre = "Champignon", origenAnimal = false, grupoAlimenticio = EnumGrupoAlimenticio.FRUTAS_Y_VERDURAS, costoMercado = 5000.0)
        val papa = Ingrediente(nombre= "Papa", origenAnimal = false, grupoAlimenticio = EnumGrupoAlimenticio.CEREALES_Y_TUBERCULOS, costoMercado = 3000.0)
        val huevo = Ingrediente(nombre = "Huevo", origenAnimal = true, grupoAlimenticio = EnumGrupoAlimenticio.PROTEINAS, costoMercado = 3000.0)

        //Locales: OK, agrego platos al final
        val localVeganoNoConfiable = Local(nombre = "Local Vegano", puntuacionTotal = 2.0, porcentajeSobreCadaPlato = 5.0)  //para pedido NO certificado + delivery local
            .apply{
                agregarMedioDePago(MedioDePago.EFECTIVO)
                agregarMedioDePago(MedioDePago.QR)
                agregarMedioDePago(MedioDePago.TRANSFERENCIA_BANCARIA)
            }
        val localNutritivoConfiable = Local(nombre = "Local Nutritivo", puntuacionTotal = 4.0, porcentajeSobreCadaPlato = 5.0) //para pedido certificado
            .apply{
                agregarMedioDePago(MedioDePago.EFECTIVO)
                agregarMedioDePago(MedioDePago.QR)
            }
        val localFifiConfiable = Local(nombre = "Local Fifi", puntuacionTotal = 5.0, porcentajeSobreCadaPlato = 5.0, porcentajeRegaliasDeAutor = 15.0)  //para delivery caro
            .apply{
                agregarMedioDePago(MedioDePago.EFECTIVO)
            }
        val localBodegon = Local(nombre = "Bodegon", puntuacionTotal = 3.0, porcentajeSobreCadaPlato = 5.0, porcentajeRegaliasDeAutor = 15.0, direccion = Direccion(calle = "Calle falsa", altura = 1500, ubicacion = Point(20, 30)))    //para cliente Fiel e Impaciente
            .apply{
                agregarMedioDePago(MedioDePago.EFECTIVO)
                agregarMedioDePago(MedioDePago.TRANSFERENCIA_BANCARIA)
            }

        //Platos: OK
        val platoVegano = Plato(nombre = "Milanesa de soja", local = localVeganoNoConfiable, valorBase = 1000.0)
            .apply{
                agregarIngrediente(soja)
                agregarIngrediente(ajo)
            }
        val platoNutritivo = Plato(nombre = "Ensalada cesar", local = localNutritivoConfiable, descripcion = "plato nutritivo y bajo en sodio", valorBase = 3000.0)     //apto cliente marketinero y conservador
            .apply{
                agregarIngrediente(lechuga)
                agregarIngrediente(pollo)
            }
        val platoAutor = Plato(nombre = "Lomo Wellington", local = localFifiConfiable, esdeAutor = true, valorBase = 10000.0)   //para clienteExquisito
            .apply{
                agregarIngrediente(lomo)
                agregarIngrediente(champignon)
            }
        val platoBodegon = Plato(nombre = "Tortilla de papa", local = localBodegon, valorBase = 1000.0)   //para clienteFiel
            .apply{
                agregarIngrediente(papa)
                agregarIngrediente(huevo)
            }

        //Delivery: OK
        val deliveryCertificado = Delivery(nombre = "Juan", tipoDeDelivery = DeliveryEsCertificado) //combinacion apta: cliente marketinero + plato nutritivo
        val deliveryCaro = Delivery(nombre = "Francisco", tipoDeDelivery = DeliveryCobraCaro)      //combinacion apta: cliente exquisito + plato autor
        val deliveryLocal = Delivery(nombre = "Pepe", tipoDeDelivery = DeliverySegunLocal(localesDeTrabajo = mutableSetOf(localVeganoNoConfiable, localBodegon, localNutritivoConfiable))) //combinacion apta: trabaja con localVegano
        //val deliverySeguro = Delivery(nombre = "Tomas", tipoDeDelivery = DeliveryHorarioSeguro(horarioSeguro= Pair(LocalTime.of(9, 0), LocalTime.of(20, 0)))) //combinacion: pedido de localBodegon(clienteFiel) coincidira con su horario pero el pedido de localFifi (conservador) no

        //Agrego Platos al Local: OK
        localVeganoNoConfiable.apply{agregarPlato(platoVegano)}
        localNutritivoConfiable.apply{agregarPlato(platoNutritivo)}
        localFifiConfiable.apply{agregarPlato(platoAutor)}
        localBodegon.apply{agregarPlato(platoBodegon)}

        //Agrego Ingredientes preferidos para clienteConservador
        clienteConservador.apply{ingredientesPreferidos.add(pollo)}
        clienteConservador.apply{ingredientesPreferidos.add(lechuga)}

        //Agrego Local preferido para clienteFiel
        clienteFiel.apply{(clienteFiel.tipoDeUsuario as usuarioFielStrategy).agregarLocalPreferido(localBodegon)}

        //Pedidos:
        val pedidoVegano = Pedido(cliente = clienteVeganoSinAntiguedad, local = localVeganoNoConfiable, delivery = deliveryLocal, medioDePago = MedioDePago.EFECTIVO).apply{
            agregarPlatoAlPedido(platoVegano)
        }
        val pedidoNutritivo = Pedido(cliente = clienteMarketineroConAntiguedad, local = localNutritivoConfiable, delivery = deliveryCertificado, medioDePago = MedioDePago.QR).apply{
            agregarPlatoAlPedido(platoNutritivo)
        }
        val pedidoCaroExquisito = Pedido(cliente = clienteExquisito, local = localFifiConfiable, delivery = deliveryCaro, medioDePago = MedioDePago.EFECTIVO, horarioPedido = LocalTime.of(22,0)).apply{
            agregarPlatoAlPedido(platoAutor)
        }
        val pedidoFiel = Pedido(cliente = clienteFiel, local = localBodegon, delivery = deliveryLocal, medioDePago = MedioDePago.EFECTIVO).apply{
            agregarPlatoAlPedido(platoBodegon)
        }
        val pedidoImpaciente = Pedido(cliente = clienteImpaciente, local = localBodegon, delivery = deliveryLocal, medioDePago = MedioDePago.EFECTIVO).apply{
            agregarPlatoAlPedido(platoBodegon)
        }
        val pedidoConservador = Pedido(cliente = clienteConservador, local = localNutritivoConfiable, delivery = deliveryLocal, medioDePago = MedioDePago.QR, horarioPedido = LocalTime.of(13,0)).apply{
            agregarPlatoAlPedido(platoNutritivo)
        }

        describe("Dado un pedido...") {
            it("El plato del pedido debe ser acorde a las preferencias del cliente") {
                clienteVeganoSinAntiguedad.aceptaPlato(pedidoVegano.platosDelPedido[0]) shouldBe true
                clienteMarketineroConAntiguedad.aceptaPlato(pedidoNutritivo.platosDelPedido[0]) shouldBe true
                clienteExquisito.aceptaPlato(pedidoCaroExquisito.platosDelPedido[0]) shouldBe true
                clienteConservador.aceptaPlato(pedidoConservador.platosDelPedido[0]) shouldBe true
                clienteFiel.aceptaPlato(pedidoFiel.platosDelPedido[0]) shouldBe true
                clienteImpaciente.aceptaPlato(pedidoImpaciente.platosDelPedido[0]) shouldBe true

                clienteVeganoSinAntiguedad.aceptaPlato(platoAutor) shouldBe false
                clienteExquisito.aceptaPlato(platoBodegon) shouldBe false
            }

            it("El plato debe pertenecer al local") {
                localVeganoNoConfiable.platosDelLocal shouldContainAll(pedidoVegano.platosDelPedido)
                localNutritivoConfiable.platosDelLocal shouldContainAll(pedidoNutritivo.platosDelPedido)
                localFifiConfiable.platosDelLocal shouldContainAll(pedidoCaroExquisito.platosDelPedido)
                localBodegon.platosDelLocal shouldContainAll(pedidoFiel.platosDelPedido)
            }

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