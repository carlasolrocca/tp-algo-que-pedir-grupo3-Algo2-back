package ar.edu.unsam.algo2

import io.kotest.core.spec.style.DescribeSpec
import io.kotest.matchers.shouldBe
import java.time.LocalTime

class CuponSpec : DescribeSpec ({
    describe("Test de Cupon"){
        it("Se vencio el cupon"){

        }
        it("Ya se aplico el cupon y se quiere volver a usar"){

        }
        it("El descuento base esta fuera de rango del porcentaje"){

        }
        it("NO se puede alpicar el cupon porque se descuenta mas de lo que se gasta"){

        }
        it("Se aplica un descuento donde tengo el pedido gratis"){

        }
        describe("Test para el cupon del dia") {
            it("Se aplica el descuento para un pedido el Lunes") {
                TODO()
            }
            it("NO se aplica el descuento por ser un dia invalido") {

            }
            it("Se aplica el descuento para un pedido con un plato especial el Miercoles") {
                TODO()
            }
        }
        describe("Test para el cupon de los locales") {
            it("Se aplica el descuento para un pedido NO certificado") {

            }
            it("Se aplica el descuento para un pedido certificado") {

            }
            it("NO se aplica el descuento porque el local no esta en la lista") {

            }
        }
        describe("Test para el cupon con tope") {
            it("Se aplica correctamente un descuento que es menor al tope") {

            }
            it("Se aplica un descuento que respeta el tope") {

            }
        }
    }
})