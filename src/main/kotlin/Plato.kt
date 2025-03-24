package ar.edu.unsam.algo2

import java.time.LocalDate
import java.time.temporal.ChronoUnit
import kotlin.math.round

abstract class Plato(
    var local: Local,
    var estrategiaPrecio: EstrategiaDePrecio
) {
    var nombre: String = "Nombre plato de autor"
    var descripcion: String = "Descripcion plato de autor"
    var fechaLanzamiento: LocalDate = LocalDate.now()
    var porcentajeDescuento: Double = 0.0
    var listaDeIngredientes: MutableSet<Ingrediente> = mutableSetOf()

    fun agregarIngrediente(nuevoIngrediente: Ingrediente) = listaDeIngredientes.add(nuevoIngrediente)

    fun removerIngrediente(sacoIngrediente: Ingrediente) = listaDeIngredientes.remove(sacoIngrediente)

    fun tieneIngrediente(ingrediente: Ingrediente) = listaDeIngredientes.contains(ingrediente)

    fun costoDeProduccion(): Double = listaDeIngredientes.sumOf { it.costoMercado }

    fun esVegano(): Boolean = listaDeIngredientes.none { it.origenAnimal }

    fun esNuevo(): Boolean = ChronoUnit.DAYS.between(fechaLanzamiento, LocalDate.now()) <= 30

    fun valorBase(): Double = estrategiaPrecio.valorBase(costoDeProduccion(), local)

    fun descuentoPorPlatoNuevo(): Double {
        val diasDesdeLanzamiento = ChronoUnit.DAYS.between(fechaLanzamiento, LocalDate.now()).toInt()
        return if (diasDesdeLanzamiento >= 21) {
            0.1
        } else {
            0.3 - (diasDesdeLanzamiento * 0.01)
        }
    }

    fun valorDeVenta(): Double {
        val precioBase = valorBase()
        val descuento = if (esNuevo()) descuentoPorPlatoNuevo() else porcentajeDescuento
        return round(precioBase * (1 - descuento) * 10) / 10
    }
}

// Otra posible solucion es que el metodo valorBase sea abstracto en la clase plato y que las clases Platocomun y PlatoDeAutor tengan su propia implementacion

class PlatoComun(
    local: Local = Local(),
) : Plato(local = local, estrategiaPrecio = PrecioPlatoComun())

class PlatoDeAutor(
    local: Local = Local(),
) : Plato(local = local, estrategiaPrecio = PrecioPlatoDeAutor())

// Strategy para calcular el valor base segun el tipo de plato
interface EstrategiaDePrecio {
    fun valorBase(costoProduccion: Double, local: Local): Double
}

class PrecioPlatoComun : EstrategiaDePrecio {
    override fun valorBase(costoProduccion: Double, local: Local): Double {
        return round((costoProduccion * (1 + local.porcentajeConPlataforma)) * 10) / 10
    }
}

class PrecioPlatoDeAutor : EstrategiaDePrecio {
    override fun valorBase(costoProduccion: Double, local: Local): Double {
        return round((costoProduccion * (1 + local.porcentajeConPlataforma + local.porcentajeRegaliasDeAutor)) * 10) / 10
    }
}