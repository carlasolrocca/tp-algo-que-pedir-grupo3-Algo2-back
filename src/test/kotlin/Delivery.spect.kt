package ar.edu.unsam.algo2

import io.kotest.core.spec.style.DescribeSpec
import io.kotest.matchers.shouldBe
import java.time.LocalTime

class DeliverySpec : DescribeSpec(
    {
        describe("Tests delivery") {
            it("Verifico que delivery trabaja en horario seguro") {
                //Arrange
                val deliverySeguro = DeliverySeguro(
                    nombre = TODO(),
                    username = TODO(),
                    password = TODO(),
                    zonaDeTrabajo = TODO(),
                    horarioSeguro = LocalTime.of(9, 0) to LocalTime.of(18, 0),
                )
                //Act
                //Assert
                deliverySeguro.horarioEsSeguro(LocalTime.of(12, 30)) shouldBe true
            }
        }
    }
)