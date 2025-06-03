package ar.edu.unsam.algo2

import io.kotest.core.spec.IsolationMode
import io.kotest.core.spec.style.DescribeSpec
import io.kotest.matchers.doubles.shouldBeLessThanOrEqual
import io.kotest.matchers.shouldBe
import io.mockk.every
import io.mockk.mockk

class AccionesUsuarioSpec : DescribeSpec({
    isolationMode = IsolationMode.InstancePerTest

    describe("Dado un Usuario que difiere acciones"){
        val usuarioTest = Usuario()         //Por defecto viene con Strategy Vegano
        val localVegano = Local(nombre = "Local Vegano")
        val localVegano2 = Local(nombre = "Local Vegano 2")
        val localGenerico = Local(nombre = "Local Generico")

        //Mockeo un plato VEGANO
        val platoMockeado = mockk<Plato>(relaxed = true)
        every { platoMockeado.esVegano() } returns true
        every { platoMockeado.local } returns localVegano

        //Mockeo un plato con CARNE
        val platoMockeado2 = mockk<Plato>(relaxed = true)
        every { platoMockeado2.esVegano() } returns false
        every { platoMockeado2.local } returns localGenerico

        val pedidoVegano1 = Pedido(cliente = usuarioTest, local = localVegano).apply {
            agregarPlatoAlPedido(platoMockeado)
        }
        //val pedidoVegano2 = Pedido(cliente = usuarioTest, local = localVegano2).apply {agregarPlatoAlPedido(platoMockeado)}

        it("OK - Usuario establece un pedido vegano"){
            val establecerPedidoCommand = EstablecerPedido(usuarioTest, pedidoVegano1) //Command para 1 pedido vegano

            usuarioTest.apply {
                agregarAccion(establecerPedidoCommand)
            }

            usuarioTest.ejecutarAccionesPendientes()
            usuarioTest.listaPedidosPendientes.size shouldBe 1
            usuarioTest.listaAccionesPendientes.size shouldBe 0
        }
        it("OK - Usuario puntua con un mismo puntaje a su lista de locales"){
            val mismoPuntajeCommand = PuntuarLocalPendiente(usuarioTest, mismoPuntaje(3.0))

            usuarioTest.apply {
                agregarAccion(mismoPuntajeCommand)
                confirmarPedidoEntregado(pedidoVegano1) //Agrega el Local a la lista de locales pendientes
            }

            usuarioTest.ejecutarAccionesPendientes()

            localVegano.puntuacionUsuarios.size shouldBe 1      //La lista de puntuacion del Local deberia ser 1
            localVegano.puntuacionUsuarios.last() shouldBe 3.0  //La ultima puntuacion recibida deberia ser la que aplico ahora
            usuarioTest.localesAPuntuar.size shouldBe 0         //Solo habia un local pendiente
        }
        it("Usuario puntua con puntaje aleatorio a su lista de locales"){
//            //Aprovecho el plato vegano y le cambio el local para que sea diferente al anterior
//            every { platoMockeado.local } returns localVegano2
//            pedidoVegano2.apply {
//                agregarPlatoAlPedido(platoMockeado)
//            }
//
//            val puntajeAleatorioCommand = PuntuarLocalPendiente(usuarioTest, puntajeAleatorio())
//
//            usuarioTest.apply {
//                agregarAccion(puntajeAleatorioCommand)
//                confirmarPedidoEntregado(pedidoVegano2)
//            }
//
//            usuarioTest.ejecutarAccionesPendientes()
//            //usuarioTest.localesAPuntuar.size shouldBe 1
//            (localVegano2.puntuacionUsuarios.last() in 1.0..5.0) shouldBe true

        }
        it("Usuario puntua con mismo puntaje de c/local a su lista de locales"){}
        it("Usuario no puede establecer pedido porque no cumple con su tipo de strategy"){}
        it("Usuario no puede puntuar un local porque no lo tiene en su lista de locales a puntuar"){}
    }
})