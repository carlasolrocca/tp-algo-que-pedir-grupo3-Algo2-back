package ar.edu.unsam.algo2

class Plato(nombre : String, descripcion : String) {
    var listaDeIngredientes = mutableListOf<Ingrediente>()

    fun agregarIngrediente(nuevoIngrediente : Ingrediente) {
        if (!this.averiguarIngredientes(nuevoIngrediente)) {    listaDeIngredientes.add(nuevoIngrediente) }//agrego nuevo ingrediente siempre y cuando no se encuentre ya en la lista
    }

    fun removerIngrediente(sacoIngrediente : Ingrediente) = listaDeIngredientes.remove(sacoIngrediente) //saco ingrediente

    fun averiguarIngredientes(ingrediente : Ingrediente) = listaDeIngredientes.contains(ingrediente) //verifico si el ingrediente se encuentra contenido en la lista

    fun costoDeProduccion(): Int {
      return listaDeIngredientes.sumOf { it.costoMercado }//sumo costo de cada ingrediente usando metodo con el que devuelven su precio
    }

    fun esVegetariano(): Boolean {
        return listaDeIngredientes.none{ it.origenAnimal } //verifico si hay ingredientes de origen animal en el plato
    }

    fun todosLosIngredientes() = listaDeIngredientes //devuelvo todos los ingredientes
}