package ar.edu.unsam.algo2

import io.kotest.assertions.throwables.shouldThrow
import io.kotest.core.spec.IsolationMode
import io.kotest.core.spec.style.DescribeSpec
import io.kotest.matchers.comparables.shouldBeGreaterThan
import io.kotest.matchers.comparables.shouldBeLessThan
import io.kotest.matchers.shouldBe
import io.mockk.*
import java.time.DayOfWeek
import java.time.LocalDate

class CuponSpec : DescribeSpec ({
    isolationMode = IsolationMode.InstancePerTest

    describe("Test de Cupon") {

        var cupon = CuponTope(0.1, 10000.0)
        val local = Local()
        var pedido = Pedido(local = local)
        var pedidoMock = mockk<Pedido>()

        var ingredienteGenerico = Ingrediente(costoMercado = 450.0)
        var platoGenerico = Plato(local = local).apply{
            valorBase = 500.0
            agregarIngrediente(ingredienteGenerico)
        }

        val diaLunes = DayOfWeek.MONDAY
        val cuponDia = CuponDia(0.1, diaLunes)

        it("Se vencio el cupon") {
            var cuponVencido = cupon.apply {
                fechaEmision = DateProvider.today().minusDays(8)
            }

            shouldThrow<CuponException.cuponExpiro> { pedido.costoTotalConCupon(cuponVencido) }
        }
        it("Ya se aplico el cupon y se quiere volver a usar"){
            cupon.aplicarCupon(pedido)      //Se simula el uso del Cupon
            cupon.yaAplicado shouldBe true
            //Se intenta aplicar el Cupon nuevamente
            shouldThrow<CuponException.cuponExpiro> { pedido.costoTotalConCupon(cupon) }
        }
        it("El descuento base esta fuera de rango del porcentaje valido"){
            var cuponPorcentajeInvalido = cupon.apply{
                porcentajeDescuento = 1.5
            }
            shouldThrow<CuponException.descuentoInvalido> { cuponPorcentajeInvalido.porcentajeBaseValido() }
        }
        it("NO se puede aplicar el cupon porque se descuenta mas de lo que se gasta"){
            //Configuro el comportamiento del mock
            every { pedidoMock.costoTotalPedido() } returns 50.0

            //Se crea un cupon con descuento alto
            val cuponAlto = cupon.apply{
                porcentajeDescuento = 0.6
                porcentajeEspecial = 0.5
                tope = 200.0
            }

            //Excepcion
            shouldThrow<CuponException.cuponExcedido> {
                cuponAlto.calcularDescuentoTotal(pedidoMock)
            }
        }
        it("Se aplica un descuento donde tengo el pedido gratis"){
            //Configuro el comportamiento del mock
            every { pedidoMock.costoTotalPedido() } returns 100.0

            //Se crea un cupon con descuento alto
            val cuponAlto = cupon.apply{
                porcentajeDescuento = 0.9
                porcentajeEspecial = 0.7
                tope = 1000.0
            }

            //Excepcion
            shouldThrow<CuponException.cuponExcedido> {
                cuponAlto.calcularDescuentoTotal(pedidoMock)
            }
        }

        describe("Test para el Cupon del dia") {

            it("Se aplica el descuento para un pedido el Lunes") {
                mockkObject(DateProvider)   //Mockea la clase DateProvider que utiliza LocalDate.now()

                every { DateProvider.today() } returns LocalDate.of(2025, 4, 28) //Fija una fecha
                //Creo un pedido que devuelva un valor de precio total
                var pedidoComun = pedido.apply{
                    agregarPlatoAlPedido(platoGenerico)
                }

                pedido.costoTotalConCupon(cuponDia) shouldBeLessThan pedidoComun.costoTotalPedido()

            }
            it("NO se aplica el descuento por ser un dia invalido") {
                mockkObject(DateProvider)
                every { DateProvider.today() } returns LocalDate.of(2025, 4, 29)

                shouldThrow<CuponException.diaInvalido> { pedido.costoTotalConCupon(cuponDia) }
            }
            it("Se aplica el descuento para un pedido con un plato especial el Lunes") {
                //Se crean mocks para dos pedidos
                val pedidoConPlatoEspecial = mockk<Pedido>()
                val pedidoSinPlatoEspecial = mockk<Pedido>()

                //Se configura el comportamiento
                every { pedidoConPlatoEspecial.tienePlatoLanzadoEl(diaLunes) } returns true
                every { pedidoSinPlatoEspecial.tienePlatoLanzadoEl(diaLunes) } returns false

                //Se mockea el costoTotalPeiddo para ambos
                every { pedidoConPlatoEspecial.costoTotalPedido() } returns 1000.0
                every { pedidoSinPlatoEspecial.costoTotalPedido() } returns 1000.0

                //Se calculan descuentos
                val descuentoConEspecial = cuponDia.descuentoEspecial(pedidoConPlatoEspecial)
                val descuentoSinEspecial = cuponDia.descuentoEspecial(pedidoSinPlatoEspecial)

                descuentoConEspecial shouldBeGreaterThan descuentoSinEspecial
            }
        }
        describe("Test para el Cupon de los locales") {
            val localValido: MutableSet<Local> = mutableSetOf(local)
            val cuponLocal = CuponLocal(0.1, localValido)

            it("Se aplica el descuento para un pedido NO certificado") {
                val descuento = pedido.costoTotalConCupon(cuponLocal)
                descuento shouldBeLessThan pedido.costoTotalPedido()
            }
            it("Se aplica el descuento para un pedido certificado") {
                val pedidoCertificado = mockk<Pedido>()

                //Se configura el comportamiento
                every { pedidoCertificado.esCertificado() } returns true
                every { pedidoCertificado.local } returns local

                //Se verifica el valor del descuento
                cuponLocal.descuentoEspecial(pedidoCertificado) shouldBe 1000.0
            }
            it("NO se aplica el descuento porque el local no esta en la lista") {
                val otroLocal = Local()
                val otroPedido = Pedido(local = otroLocal)

                shouldThrow<CuponException.localInvalido> {
                    otroPedido.costoTotalConCupon(cuponLocal)
                }
            }
        }
        describe("Test para el Cupon con tope") {
            val pedidoMock = mockk<Pedido>()
            it("Se aplica correctamente un descuento que es menor al tope") {
                val cupon = CuponTope(0.1, 100.0)

                every { pedidoMock.costoTotalPedido() } returns 500.0

                cupon.calcularDescuentoTotal(pedidoMock) shouldBe 50.0
            }
            it("Se aplica un descuento que respeta el tope") {
                val cupon = CuponTope(0.5, 500.0)

                every { pedidoMock.costoTotalPedido() } returns 2000.0

                cupon.calcularDescuentoTotal(pedidoMock) shouldBe 500.0
            }
        }
    }
})