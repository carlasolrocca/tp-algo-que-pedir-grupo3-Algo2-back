package ar.edu.unsam.algo2

import io.kotest.assertions.throwables.shouldThrow
import io.kotest.core.spec.style.DescribeSpec
import io.kotest.matchers.shouldBe
import java.time.LocalDate

class UsuariosSpec : DescribeSpec({
    describe("Tests Usuarios") {
        it("Agrego ingredientes a favoritos y prohibidos y ambos existen."){
            val UsuarioCorrecto = Usuario("pepe", "Pepe", "pepe@pepe.com","pepe123", LocalDate.now(), 15, mutableSetOf(),mutableSetOf())
            val preferido = Ingrediente("avena", 20, EnumGrupoAlimenticio.CEREALES_Y_TUBERCULOS, origenAnimal = false)
            val prohibido = Ingrediente("tomate", 10, EnumGrupoAlimenticio.FRUTAS_Y_VERDURAS, false)
            UsuarioCorrecto.agregar_preferido(preferido)
            UsuarioCorrecto.agregar_prohibido(prohibido)

            UsuarioCorrecto.ingredientes_preferidos.contains(preferido) shouldBe true
            UsuarioCorrecto.ingredientes_prohibidos.contains(prohibido) shouldBe true
        }
        it("Agrego ingredientes iguales a favoritos y prohibidos y no me lo permite."){
            val UsuarioCorrecto = Usuario("pepe", "Pepe", "pepe@pepe.com","pepe123", LocalDate.now(), 15, mutableSetOf(),mutableSetOf())
            val preferido = Ingrediente("avena", 20, EnumGrupoAlimenticio.CEREALES_Y_TUBERCULOS, origenAnimal = false)
            val exception = shouldThrow<IllegalArgumentException> {
                UsuarioCorrecto.agregar_preferido(preferido)
                UsuarioCorrecto.agregar_prohibido(preferido)
            }
        }
    }
})