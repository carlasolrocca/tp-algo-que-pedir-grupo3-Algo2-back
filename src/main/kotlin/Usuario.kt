package ar.edu.unsam.algo2

import java.time.LocalDate

class Usuario(
    var nombre: String,
    var apellido: String,
    var username: String,
    var password: String,
    var fecha_nacimiento: LocalDate,
    var edad: Int,
    var ingredientes_preferidos : MutableSet<Ingrediente>,
    var ingredientes_prohibidos : MutableSet<Ingrediente>
){
    init{
        require(ingredientes_preferidos.intersect(ingredientes_prohibidos).isEmpty()) //metodo que se ejecuta al intentar instanciar el objeto
    }

    fun agregar_preferido(ingrediente: Ingrediente){
        require(!ingredientes_prohibidos.contains(ingrediente))
        ingredientes_preferidos.add(ingrediente)
    }

    fun agregar_prohibido(ingrediente: Ingrediente){
        require(!ingredientes_preferidos.contains(ingrediente))
        ingredientes_prohibidos.add(ingrediente)
    }

}