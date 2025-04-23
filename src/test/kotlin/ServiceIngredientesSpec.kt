package ar.edu.unsam.algo2

import ar.edu.unsam.algo2.repositorios.Repositorio
import ar.edu.unsam.algo2.repositorios.Repositorios
import ar.edu.unsam.algo2.servicios.IServiceIngredientes
import ar.edu.unsam.algo2.servicios.ServicioIngredientes
import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import com.fasterxml.jackson.module.kotlin.readValue
import io.kotest.core.spec.IsolationMode
import io.kotest.core.spec.style.DescribeSpec
import io.kotest.matchers.maps.shouldContain
import io.kotest.matchers.shouldBe
import io.kotest.matchers.shouldNotBe
import io.mockk.every
import io.mockk.mockk
import java.io.File

class ServicioIngredientesSpec : DescribeSpec({
    isolationMode = IsolationMode.InstancePerTest

    describe("Servicios de Ingredientes") {

        val mockRepositorioIngrediente = mockRepositorio()
        val mockServiceIngrediente = mockService()
        val servicio = ServicioIngredientes(service = mockServiceIngrediente, repositorio = mockRepositorioIngrediente)

        servicio.actualizarRepositorioIngrediente()

        it("Crear nuevos ingredientes a partir de un servicio externo") {

            val ingredientesCreadoSinId = mockRepositorioIngrediente.getById(4)
            ingredientesCreadoSinId shouldNotBe null
            ingredientesCreadoSinId?.nombre shouldBe "Arroz"

            val ingredienteCreadoSinId2 = mockRepositorioIngrediente.getById(5)
            ingredienteCreadoSinId2 shouldNotBe null
            ingredienteCreadoSinId2?.nombre shouldBe "Pollo"
        }

        it("Actualiza un ingrediente existente en el repositorio") {

            mockRepositorioIngrediente.getById(1)?.nombre shouldBe "Leche"
            mockRepositorioIngrediente.getById(2)?.nombre shouldBe "Manzana"
            mockRepositorioIngrediente.getById(3)?.nombre shouldBe "Azúcar"
        }
    }
})

class StubService(val json: String) : IServiceIngredientes {
    override fun getIngredientes() = json
}

fun mockService(): IServiceIngredientes {
    val json = """[
  {
	"id": 22,
	"nombre": "Leche",
	"costo": 200.5,
	"grupo": "LACTEOS",
	"origenAnimal": true
  },
  {
	"nombre": "Arroz",
	"costo": 100.5,
	"grupo": "CEREALES_Y_TUBERCULOS",
	"origenAnimal": false
  },
]""".trimIndent()
    val listaIngredientesJson = File("src/test/resources/ListaIngredientesServicio.json").readText()
    val mockService = mockk<IServiceIngredientes>()
    every { mockService.getIngredientes() } returns listaIngredientesJson
    return mockService
}

fun mockRepositorio(): Repositorio<Ingrediente> {
    val repositorio = Repositorios.ingrediente

    val ingredienteId1 = Ingrediente()
    val ingredienteId2 = Ingrediente()
    val ingredienteId3 = Ingrediente()

    repositorio.create(ingredienteId1)
    repositorio.create(ingredienteId2)
    repositorio.create(ingredienteId3)
    return repositorio
}