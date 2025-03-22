package ar.edu.unsam.algo2

import java.time.LocalDate
import java.time.temporal.ChronoUnit

class Plato() {
    var nombre : String = "Nombre del Plato"
    var descripcion : String = "Descripción del Plato"
    var esDeAutor: Boolean = false
    var fechaLanzamiento: LocalDate = LocalDate.now()
    var valorBase: Double = 0.0
    var listaDeIngredientes = mutableSetOf<Ingrediente>() //Provee un getter

    fun agregarIngrediente(nuevoIngrediente : Ingrediente) {
        listaDeIngredientes.add(nuevoIngrediente)
    }

    fun removerIngrediente(sacoIngrediente : Ingrediente) = listaDeIngredientes.remove(sacoIngrediente)

    fun tieneIngrediente(ingrediente : Ingrediente) = listaDeIngredientes.contains(ingrediente)

    //sumo costo de cada ingrediente usando metodo con el que devuelven su precio
    fun costoDeProduccion(): Double = listaDeIngredientes.sumOf { it.costoMercado }


    fun esVegano(): Boolean = listaDeIngredientes.none{ it.origenAnimal }


    fun valorDeVenta(): Double {
        return 0.0
    }

    fun esNuevo(): Boolean = ChronoUnit.DAYS.between(fechaLanzamiento, LocalDate.now()) <= 30

}