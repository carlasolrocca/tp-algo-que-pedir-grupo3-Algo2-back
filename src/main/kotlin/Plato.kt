package ar.edu.unsam.algo2

class Plato(nombre : String, descripcion : String) {
    var listaDeIngredientes = mutableListOf<String>()

    fun costoDeProduccion() {
        listaDeIngredientes.sumOf { ingrediente.precio() }//sumo costo de cada ingrediente usando metodo con el que devuelven su precio
    }
}