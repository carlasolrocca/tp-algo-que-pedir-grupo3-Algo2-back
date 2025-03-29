package ar.edu.unsam.algo2

import io.kotest.core.spec.style.DescribeSpec
import io.kotest.matchers.shouldBe
import io.kotest.matchers.types.shouldBeInstanceOf
import org.uqbar.geodds.Polygon
import java.time.LocalTime

class DeliverySpec : DescribeSpec({
        describe("Tests delivery") {
            val delivery = Delivery()
            it("Zona de trabajo funciona con 3 puntos"){
                val zona = delivery.zonaDeTrabajo()

                zona.shouldBeInstanceOf<Polygon>()
            }
        }
    }
)