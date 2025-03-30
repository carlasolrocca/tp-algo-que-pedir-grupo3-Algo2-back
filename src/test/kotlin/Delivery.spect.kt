package ar.edu.unsam.algo2

import io.kotest.assertions.throwables.shouldThrow
import io.kotest.core.spec.style.DescribeSpec
import io.kotest.matchers.shouldBe
import io.kotest.matchers.types.shouldBeInstanceOf
import org.uqbar.geodds.Polygon
import org.uqbar.geodds.Point
import java.time.LocalTime

class DeliverySpec : DescribeSpec({
        describe("Tests delivery") {
            it("Zona de trabajo funciona con 3 puntos"){
                val delivery = Delivery()

                delivery.zonaDeTrabajo().shouldBeInstanceOf<Polygon>()
            }
            it("Zona de trabajo no funciona con menos de 3 puntos"){
                val deliveryMenosDeTresPuntos = Delivery().apply { puntosZona = setOf(Point(30, 50), Point(40, 20)) } //zona con 2 puntos

                shouldThrow<DeliveryException>{deliveryMenosDeTresPuntos.zonaDeTrabajo()}
            }
            it("No se acepta pedido si no está preparado"){
                val pedidoNoPreparado = Pedido()
                val deliveryNoPreparado = Delivery()
                val exceptionNopreparado = shouldThrow<DeliveryException>{deliveryNoPreparado.aceptaPedido(pedidoNoPreparado)}

                exceptionNopreparado shouldBe DeliveryException.pedidoNoEstaPreparado() //verifico que sea la exception correcta
            }
            it("No se acepta pedido si local se encuentra fuera de zona de trabajo"){
                val localFueraDeZona = Local(direccion =  Direccion(ubicacion = Point(3, 6))) //local fuera de zona de trabajo
                val pedidoFueraDeZona = Pedido(local = localFueraDeZona, estadoDelPedido = EnumEstadosPedido.PREPARADO)
                val delivery = Delivery(puntosZona = setOf(Point(4, 2), Point(2, 4), Point(1, 1)))
                val exceptionLocalFueraDeZona = shouldThrow<DeliveryException> {delivery.aceptaPedido(pedidoFueraDeZona)}

                exceptionLocalFueraDeZona shouldBe DeliveryException.localFueraDeZonaDeTrabajo() //se lanza la excepción correspondiente a local fuera de zona de trabajo
            }
            it("No se acepta pedido si entrega está fuera de zona de trabajo"){
                val localDentroDeZona = Local(direccion = Direccion(ubicacion = Point(2, 2))) //local dentro de zona de trabajo
                val clienteFueraDeZona = Usuario(direccion = Direccion(ubicacion = Point(3, 6))) //entrega fuera de la zona de trabajo
                val pedidoDentroDeZona = Pedido(local = localDentroDeZona, estadoDelPedido = EnumEstadosPedido.PREPARADO, cliente = clienteFueraDeZona)
                val delivery = Delivery(puntosZona = setOf(Point(4, 2), Point(2, 4), Point(1, 1)))
                val exceptionClienteFueraDeZona = shouldThrow<DeliveryException> {delivery.aceptaPedido(pedidoDentroDeZona)}

                exceptionClienteFueraDeZona shouldBe DeliveryException.entregaFueraDeZonaDeTrabajo() //se lanza la excepción correspondiente a entrega fuera de zona de trabajo
            }
            it("Delivery acepta pedido al cumplirse todas las condiciones"){
                val localDentroDeZona = Local(direccion = Direccion(ubicacion = Point(2, 2)))
                val clienteDentroDeZona = Usuario(direccion = Direccion(ubicacion = Point(2, 3)))
                val pedidoDentroDeZona = Pedido(local = localDentroDeZona, cliente = clienteDentroDeZona, estadoDelPedido = EnumEstadosPedido.PREPARADO)
                val delivery = Delivery(puntosZona = setOf(Point(4, 2), Point(2, 4), Point(1, 1)))

                delivery.aceptaPedido(pedidoDentroDeZona) shouldBe true
            }
            it("Delivery con horario seguro no acepta pedido fuera de rango horario"){
                val localDentroDeZona = Local(direccion = Direccion(ubicacion = Point(2, 2)))
                val clienteDentroDeZona = Usuario(direccion = Direccion(ubicacion = Point(2, 3)))
                val pedidoFueraDeHorario = Pedido(local = localDentroDeZona, cliente = clienteDentroDeZona, estadoDelPedido = EnumEstadosPedido.PREPARADO, horarioPedido = LocalTime.of(20, 0))
                val deliveryHorarioSeguro = Delivery(tipoDeDelivery = DeliveryHorarioSeguro(), puntosZona = setOf(Point(4, 2), Point(2, 4), Point(1, 1)))

                //se instanció pedido a las 20hs y el rango de horario seguro para el delivery es de 9hs a 18hs
                deliveryHorarioSeguro.aceptaPedido(pedidoFueraDeHorario) shouldBe false
            }
            it("Delivery con horario seguro acepta pedido dentro de rango horario"){
                val localDentroDeZona = Local(direccion = Direccion(ubicacion = Point(2, 2)))
                val clienteDentroDeZona = Usuario(direccion = Direccion(ubicacion = Point(2, 3)))
                val pedidoEnHorario = Pedido(local = localDentroDeZona, cliente = clienteDentroDeZona, estadoDelPedido = EnumEstadosPedido.PREPARADO, horarioPedido = LocalTime.of(14, 0))
                val deliveryHorarioseguro = Delivery(tipoDeDelivery = DeliveryHorarioSeguro(), puntosZona = setOf(Point(4, 2), Point(2, 4), Point(1, 1)))

                //se instanció pedido a las 14hs y el rango de horario seguro para el delivery es de 9hs a 18hs
                deliveryHorarioseguro.aceptaPedido(pedidoEnHorario) shouldBe true
            }
            it("Delivery cobra caro no acepta pedido inferior a 30000"){
                val localDentroDeZona = Local(direccion = Direccion(ubicacion = Point(2, 2)))
                val clienteDentroDeZona = Usuario(direccion = Direccion(ubicacion = Point(2, 3)))
                val platoBarato =  Plato(local = localDentroDeZona, valorBase = 1.0) //plato con valor base de 1 será inferior a 30mil
                val pedidoBarato = Pedido(local = localDentroDeZona, cliente = clienteDentroDeZona, estadoDelPedido = EnumEstadosPedido.PREPARADO, horarioPedido = LocalTime.of(14, 0))
                val deliveryCobraCaro = Delivery(tipoDeDelivery = DeliveryCobraCaro, puntosZona = setOf(Point(4, 2), Point(2, 4), Point(1, 1)))

                localDentroDeZona.agregarPlato(platoBarato) //agrego plato al local
                pedidoBarato.agregarPlatoAlPedido(platoBarato) //agrego plato al pedido

                deliveryCobraCaro.aceptaPedido(pedidoBarato) shouldBe false
            }
        }
    }
)