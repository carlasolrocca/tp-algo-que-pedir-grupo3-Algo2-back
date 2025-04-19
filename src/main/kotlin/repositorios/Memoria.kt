package ar.edu.unsam.algo2.repositorios
import ar.edu.unsam.algo2.*


// Deprecado
abstract class Memoria<T> {
    var idActual: Int = 0
    val memoria: MutableMap<Int, T> = mutableMapOf()
}



object MemoriaUsuario : Memoria<Usuario>()

object MemoriaLocal: Memoria<Local>()

object MemoriaDelivery: Memoria<Delivery>()

object MemoriaIngrediente: Memoria<Ingrediente>()

object MemoriaPlato: Memoria<Plato>()

//object MemoriaCupon: Memoria<Cupon>()