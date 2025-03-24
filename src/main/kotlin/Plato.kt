package ar.edu.unsam.algo2

class Plato(var nombre : String = "Default", val descripcion : String = "Default") {
    val listaDeIngredientes = mutableSetOf<Ingrediente>() //Provee un getter

    fun agregarIngrediente(nuevoIngrediente : Ingrediente) {
        listaDeIngredientes.add(nuevoIngrediente)
    }

    fun removerIngrediente(sacoIngrediente : Ingrediente) = listaDeIngredientes.remove(sacoIngrediente)

    fun tieneIngrediente(ingrediente : Ingrediente) = listaDeIngredientes.contains(ingrediente)

    fun costoDeProduccion(): Double {
      return listaDeIngredientes.sumOf { it.costoMercado }//sumo costo de cada ingrediente usando metodo con el que devuelven su precio
    }

    fun esVegano(): Boolean {
        return listaDeIngredientes.none{ it.origenAnimal }
    }
}