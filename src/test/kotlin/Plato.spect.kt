package ar.edu.unsam.algo2

import io.kotest.core.spec.style.DescribeSpec
import io.kotest.matchers.shouldBe
import java.time.LocalDate

class PlatosSpec : DescribeSpec({
  describe("Tests plato"){
      describe("Agrego y quito ingredientes"){
          it("agrego ingrediente a un plato"){
              // Arrange
              val ingrediente = Ingrediente(costoMercado = 0.0, grupoAlimenticio = EnumGrupoAlimenticio.CEREALES_Y_TUBERCULOS, origenAnimal = false)
              val plato = PlatoComun()
              // Act
              plato.agregarIngrediente(ingrediente)
              // Assert
              plato.tieneIngrediente(ingrediente) shouldBe true
          }
          it("Elimino Ingrediente"){
              //Arrange
              val ingredientePermanente = Ingrediente(costoMercado =  3000.0, grupoAlimenticio = EnumGrupoAlimenticio.LACTEOS, origenAnimal = true)
              val ingredienteARemover = Ingrediente(costoMercado = 7000.0, grupoAlimenticio = EnumGrupoAlimenticio.FRUTAS_Y_VERDURAS, origenAnimal = false)

              val platoPrincipal = PlatoComun()

              //Act
              platoPrincipal.agregarIngrediente(ingredientePermanente)
              platoPrincipal.agregarIngrediente(ingredienteARemover)

              //Assert
              platoPrincipal.tieneIngrediente(ingredienteARemover) shouldBe true
              platoPrincipal.removerIngrediente(ingredienteARemover)
              platoPrincipal.tieneIngrediente(ingredienteARemover) shouldBe false
          }

          it("Que el plato no tenga ingredientes duplicados"){
              //Arrange
              val ingredienteUnico = Ingrediente(costoMercado = 50.0,grupoAlimenticio =  EnumGrupoAlimenticio.FRUTAS_Y_VERDURAS,origenAnimal = false)
              val ingredienteDuplicado = Ingrediente (costoMercado = 40.0,grupoAlimenticio =  EnumGrupoAlimenticio.FRUTAS_Y_VERDURAS,origenAnimal = false)

              val platoSinDuplicados = PlatoComun()

              //Act
              platoSinDuplicados.agregarIngrediente(ingredienteUnico)
              platoSinDuplicados.agregarIngrediente(ingredienteDuplicado)
              platoSinDuplicados.agregarIngrediente(ingredienteDuplicado)

              //Assert
              platoSinDuplicados.listaDeIngredientes.count{it == ingredienteDuplicado} shouldBe 1
          }

      }
      describe("Calcular costo"){
          it("El costo de producción del plato es igual a la sumatoria del costo de sus ingredientes"){
              //Arrange
              val ingrediente1 = Ingrediente(costoMercado = 10.0,grupoAlimenticio = EnumGrupoAlimenticio.FRUTAS_Y_VERDURAS, origenAnimal = false)
              val ingrediente2 = Ingrediente(costoMercado = 30.0,grupoAlimenticio = EnumGrupoAlimenticio.FRUTAS_Y_VERDURAS, origenAnimal = false)

              val platoConDosIngredientes = PlatoComun()
              //Act
              platoConDosIngredientes.agregarIngrediente(ingrediente1)
              platoConDosIngredientes.agregarIngrediente(ingrediente2)
              //Assert
              platoConDosIngredientes.costoDeProduccion() shouldBe ingrediente1.costoMercado + ingrediente2.costoMercado
          }
          it("Costo total plato de autor (costo produccion + regalias + porcentaje plataforma"){
              //Arrange
              val local = Local().apply {
                  porcentajeRegaliasDeAutor = 0.03
                  porcentajeConPlataforma = 0.10
              }
              val platoDeAutor = PlatoDeAutor(local = local)
              val ingredientePlatoAutor = Ingrediente(costoMercado = 50.0, grupoAlimenticio = EnumGrupoAlimenticio.LACTEOS, origenAnimal = false)
              //Act
              platoDeAutor.agregarIngrediente(ingredientePlatoAutor)
              //Assert
              platoDeAutor.valorBase() shouldBe 56.5
          }
          it("Costo total plato comun (costo produccion + porcentaje plataforma"){
              //Arrange
              val local = Local().apply {
                  porcentajeRegaliasDeAutor = 0.03
                  porcentajeConPlataforma = 0.10
              }
              val platoComun = PlatoComun(local = local)
              val ingredientePlatoComun = Ingrediente(costoMercado = 50.0, grupoAlimenticio = EnumGrupoAlimenticio.LACTEOS, origenAnimal = false)
              //Act
              platoComun.agregarIngrediente(ingredientePlatoComun)
              //Assert
              platoComun.valorBase() shouldBe 55.0
          }
      }
      describe("Calcular precio de venta"){
          it("Precio plato de autor nuevo"){
              //Arrange
              val local = Local().apply {
                  porcentajeRegaliasDeAutor = 0.03
                  porcentajeConPlataforma = 0.10
              }
              val platoDeAutor = PlatoDeAutor(local = local).apply {
                  fechaLanzamiento = LocalDate.now().minusDays(20)
              }
              val ingredientePlatoAutor = Ingrediente(costoMercado = 50.0, grupoAlimenticio = EnumGrupoAlimenticio.LACTEOS, origenAnimal = false)
              //Act
              platoDeAutor.agregarIngrediente(ingredientePlatoAutor)
              //Assert
              platoDeAutor.valorDeVenta() shouldBe 50.8
          }
          it("Precio plato de autor viejo con descuento"){
              //Arrange
              val local = Local().apply {
                  porcentajeRegaliasDeAutor = 0.03
                  porcentajeConPlataforma = 0.10
              }
              val platoDeAutor = PlatoDeAutor(local = local).apply {
                  fechaLanzamiento = LocalDate.now().minusDays(32)
                  porcentajeDescuento = 0.15
              }
              val ingredientePlatoAutor = Ingrediente(costoMercado = 50.0, grupoAlimenticio = EnumGrupoAlimenticio.LACTEOS, origenAnimal = false)
              //Act
              platoDeAutor.agregarIngrediente(ingredientePlatoAutor)
              //Assert
              platoDeAutor.valorDeVenta() shouldBe 48.0
          }
          it("Precio plato comun nuevo") {
              // Arrange
              val local = Local().apply {
                  porcentajeConPlataforma = 0.10
              }
              val platoComun = PlatoComun(local = local).apply {
                  fechaLanzamiento = LocalDate.now().minusDays(10)
              }
              val ingrediente = Ingrediente(costoMercado = 40.0, grupoAlimenticio = EnumGrupoAlimenticio.FRUTAS_Y_VERDURAS, origenAnimal = false)
              // Act
              platoComun.agregarIngrediente(ingrediente)
              // Assert
              platoComun.valorDeVenta() shouldBe 35.2
          }
          it("Precio plato comun viejo") {
              // Arrange
              val local = Local().apply {
                  porcentajeConPlataforma = 0.10
              }
              val platoComun = PlatoComun(local = local).apply {
                  fechaLanzamiento = LocalDate.now().minusDays(40)
                  porcentajeDescuento = 0.20
              }
              val ingrediente = Ingrediente(costoMercado = 40.0, grupoAlimenticio = EnumGrupoAlimenticio.FRUTAS_Y_VERDURAS, origenAnimal = false)
              // Act
              platoComun.agregarIngrediente(ingrediente)
              // Assert
              platoComun.valorDeVenta() shouldBe 35.2
          }
      }
      describe("Propiedades del plato"){
          it("un plato es vegano"){
              //Arrange
              val ingredienteVegano1 = Ingrediente (costoMercado = 100.0, grupoAlimenticio = EnumGrupoAlimenticio.FRUTAS_Y_VERDURAS, origenAnimal = false)
              val ingredienteVegano2 = Ingrediente (costoMercado = 100.0, grupoAlimenticio = EnumGrupoAlimenticio.CEREALES_Y_TUBERCULOS, origenAnimal = false)

              val platoVegano = PlatoComun ()
              //Act
              platoVegano.agregarIngrediente(ingredienteVegano1)
              platoVegano.agregarIngrediente(ingredienteVegano2)
              //Assert
              platoVegano.esVegano() shouldBe true
          }
          it("un plato NO es vegano"){
              //Arrange
              val ingredienteOrigenAnimal1 = Ingrediente (costoMercado = 100.0, grupoAlimenticio = EnumGrupoAlimenticio.LACTEOS, origenAnimal = true)
              val ingredienteOrigenAnimal2 = Ingrediente (costoMercado = 100.0, grupoAlimenticio = EnumGrupoAlimenticio.PROTEINAS, origenAnimal = true)

              val platoNoVegano = PlatoComun ()
              //Act
              platoNoVegano.agregarIngrediente(ingredienteOrigenAnimal1)
              platoNoVegano.agregarIngrediente(ingredienteOrigenAnimal2)
              //Assert
              platoNoVegano.esVegano() shouldBe false
          }
          it("Un plato es nuevo"){
              //Arrange
              val platoNuevo = PlatoComun ().apply {
                  fechaLanzamiento = LocalDate.now().minusDays(30)
              }
              //Assert
              platoNuevo.esNuevo() shouldBe true
          }
      }
  }
})

