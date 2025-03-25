package ar.edu.unsam.algo2

import io.kotest.assertions.throwables.shouldThrow
import io.kotest.core.spec.style.DescribeSpec
import io.kotest.matchers.shouldBe
import java.time.LocalDate
import java.awt.Point

class UsuariosSpec : DescribeSpec({
    describe("Tests Usuarios") {
        it("Agrego ingredientes a favoritos y prohibidos y ambos existen."){
            val usuarioCorrecto = Usuario()
            val preferido = Ingrediente("avena")
            val prohibido = Ingrediente("tomate")
            usuarioCorrecto.agregarPreferido(preferido)
            usuarioCorrecto.agregarProhibido(prohibido)

            usuarioCorrecto.ingredientesPreferidos.contains(preferido) shouldBe true
            usuarioCorrecto.ingredientesProhibidos.contains(prohibido) shouldBe true
        }
        it("Agrego ingredientes prohibidos a preferidos y no me lo permite.") {
            val usuarioCorrecto = Usuario()
            val ingredienteFavorito = Ingrediente("avena")

            usuarioCorrecto.agregarPreferido(ingredienteFavorito)

            val exception = shouldThrow<UsuarioException.IngredientePreferido> {
                usuarioCorrecto.agregarProhibido(ingredienteFavorito)
            }

            exception.message shouldBe "El ingrediente avena está en la lista de preferidos"
        }
        it("Agrego ingredientes preferidos a prohibidos y no me lo permite.") {
            val usuarioCorrecto = Usuario()
            val ingredienteProhibido = Ingrediente("mondongo")

            usuarioCorrecto.agregarProhibido(ingredienteProhibido)

            val exception = shouldThrow<UsuarioException.IngredienteProhibido> {
                usuarioCorrecto.agregarPreferido(ingredienteProhibido)
            }

            exception.message shouldBe "El ingrediente mondongo está en la lista de prohibidos"
        }
        it("Valido la edad del usuario"){
            val usuarioConEdadFija = Usuario(fechaNacimiento = LocalDate.now().minusYears(25))

            usuarioConEdadFija.obtenerEdad() shouldBe 25
        }
    }
})