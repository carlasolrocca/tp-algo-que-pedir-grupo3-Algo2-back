package ar.edu.unsam.algo2

class Plato(nombre : String, descripcion : String) {
    var listaDeIngredientes = mutableListOf<Ingrediente>()

    fun agregarIngrediente(nuevoIngrediente : Ingrediente) {
        if (!this.averiguarIngredientes(nuevoIngrediente)) {    listaDeIngredientes.add(nuevoIngrediente) }
    }

    fun removerIngrediente(sacoIngrediente : Ingrediente) = listaDeIngredientes.remove(sacoIngrediente)

    fun averiguarIngredientes(ingrediente : Ingrediente) = listaDeIngredientes.contains(ingrediente)

    fun costoDeProduccion(): Int {
      return listaDeIngredientes.sumOf { it.costoMercado }//sumo costo de cada ingrediente usando metodo con el que devuelven su precio
    }

    fun esVegetariano(): Boolean {
        return listaDeIngredientes.none{ it.origenAnimal }
    }

    fun todosLosIngredientes() = listaDeIngredientes
}