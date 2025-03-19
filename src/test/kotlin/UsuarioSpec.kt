package ar.edu.unsam.algo2

import io.kotest.assertions.throwables.shouldThrow
import io.kotest.core.spec.style.DescribeSpec
import io.kotest.matchers.shouldBe
import java.time.LocalDate

class UsuariosSpec : DescribeSpec({
    describe("Tests Usuarios") {
        it("Agrego ingredientes a favoritos y prohibidos y ambos existen."){
            val usuarioCorrecto = Usuario("pepe", "Pepe", "pepe@pepe.com","pepe123", LocalDate.now())
            val preferido = Ingrediente("avena", 20.0, EnumGrupoAlimenticio.CEREALES_Y_TUBERCULOS, origenAnimal = false)
            val prohibido = Ingrediente("tomate", 10.0, EnumGrupoAlimenticio.FRUTAS_Y_VERDURAS, false)
            usuarioCorrecto.agregarPreferido(preferido)
            usuarioCorrecto.agregarProhibido(prohibido)

            usuarioCorrecto.ingredientesPreferidos.contains(preferido) shouldBe true
            usuarioCorrecto.ingredientesProhibidos.contains(prohibido) shouldBe true
        }
        it("Agrego ingredientes iguales a favoritos y prohibidos y no me lo permite."){
            val usuarioCorrecto = Usuario("pepe", "Pepe", "pepe@pepe.com","pepe123", LocalDate.now())
            val preferido = Ingrediente("avena", 20.0, EnumGrupoAlimenticio.CEREALES_Y_TUBERCULOS, origenAnimal = false)
            val exception = shouldThrow<IllegalArgumentException> {
                usuarioCorrecto.agregarPreferido(preferido)
                usuarioCorrecto.agregarProhibido(preferido)
            }
        }
        it("Valido la edad del usuario"){
            val usuarioConEdadFija = Usuario("Pepe", "Lopez", "pepe@pepe.com","pepe123", LocalDate.now().minusYears(25))

            usuarioConEdadFija.obtenerEdad() shouldBe 25
        }
    }
})