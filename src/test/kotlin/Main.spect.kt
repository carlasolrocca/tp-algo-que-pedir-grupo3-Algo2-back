package ar.edu.unsam.algo2

import io.kotest.core.spec.style.DescribeSpec
import io.kotest.matchers.shouldBe

class PlatosSpec : DescribeSpec({
  describe("Ingredientes plato"){
      it("agrego ingrediente"){
          // Arrange
          val avena = Ingrediente("avena", 20, EnumGrupoAlimenticio.CEREALES_Y_TUBERCULOS, origenAnimal = false)
          val platoAvena = Plato("plato_avena", "un plato con avena")
          // Act
          platoAvena.agregarIngrediente(avena)
          // Assert
          platoAvena.averiguarIngredientes(avena) shouldBe true
      }
  }
})

