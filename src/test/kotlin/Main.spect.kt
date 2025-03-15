package ar.edu.unsam.algo2

import io.kotest.core.spec.style.DescribeSpec
import io.kotest.matchers.shouldBe

class PlatosSpec : DescribeSpec({
  describe("Tests plato"){
      it("agrego ingrediente"){
          // Arrange
          val avena = Ingrediente("avena", 20, EnumGrupoAlimenticio.CEREALES_Y_TUBERCULOS, origenAnimal = false)
          val platoAvena = Plato("plato_avena", "un plato con avena")
          // Act
          platoAvena.agregarIngrediente(avena)
          // Assert
          platoAvena.averiguarIngredientes(avena) shouldBe true
      }

      it("averiguo costo produccion"){
          //Arrange
          val tomate = Ingrediente("tomate", 10, EnumGrupoAlimenticio.FRUTAS_Y_VERDURAS, false)
          val fideos = Ingrediente("fideos", 30, EnumGrupoAlimenticio.CEREALES_Y_TUBERCULOS, false)

          val fideosConSalsa = Plato("fideos con salsa", "fideos con salsa")
          //Act
          fideosConSalsa.agregarIngrediente(tomate)
          fideosConSalsa.agregarIngrediente(fideos)
          //Assert
          fideosConSalsa.costoDeProduccion() shouldBe tomate.costoMercado + fideos.costoMercado
      }

      it("Plato vegetariano"){
          //Arrange
          val carne = Ingrediente ("carne", 100, EnumGrupoAlimenticio.PROTEINAS, true)
          val papas = Ingrediente ("papas", 20, EnumGrupoAlimenticio.CEREALES_Y_TUBERCULOS, false)

          val asado = Plato("asado", "asado")
          val papasFritas = Plato ("papas fritas", "papas fritas")
          //Act
          asado.agregarIngrediente(carne)
          papasFritas.agregarIngrediente(papas)
          //Assert
          asado.esVegetariano() shouldBe false
          papasFritas.esVegetariano() shouldBe true
      }

      it("Elimino Ingrediente"){
          //Arrange
          val muzzarella = Ingrediente("Muzzarella", 3000, EnumGrupoAlimenticio.LACTEOS, true)
          val salsaDeTomate = Ingrediente("Salsa de tomate", 7000, EnumGrupoAlimenticio.FRUTAS_Y_VERDURAS, false)

          val pizza = Plato("Pizza", "Pizza triste")

          //Act
          pizza.agregarIngrediente(salsaDeTomate)
          pizza.agregarIngrediente(muzzarella)

          //Assert
          pizza.averiguarIngredientes(muzzarella) shouldBe true
          pizza.removerIngrediente(muzzarella)
          pizza.averiguarIngredientes(muzzarella) shouldBe false
      }

      it("Que el plato no tenga ingredientes duplicados"){
          //Arrange
          val pepino = Ingrediente("Pepino", 50, EnumGrupoAlimenticio.FRUTAS_Y_VERDURAS, false)
          val manzana = Ingrediente ("Manzana", 40, EnumGrupoAlimenticio.FRUTAS_Y_VERDURAS, false)

          val ensalada = Plato("ApplePep", "Ensalada con pepino y manzana")

          //Act
          ensalada.agregarIngrediente(pepino)
          ensalada.agregarIngrediente(pepino)
          ensalada.agregarIngrediente(manzana)

          //Assert
          ensalada.todosLosIngredientes().count{it == pepino} shouldBe 1
      }
  }
})

