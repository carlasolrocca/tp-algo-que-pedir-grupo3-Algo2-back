package ar.edu.unsam.algo2.repositorios

import ar.edu.unsam.algo2.*
import com.fasterxml.jackson.annotation.JsonProperty

abstract class TipoRepositorio {
    @JsonProperty("id") var id: Int? = null
}

class Repositorio<T : TipoRepositorio>(
    private val searcher: SearchStrategy<T>
) {
    var idActual: Int = 0
    val memoria: MutableMap<Int, T> = mutableMapOf()

    fun create(objeto: T) {
        // Lanza una excepcion del tipo IllegalArgumentException si no cumple la condicion
        require(objeto.id == null) { "El objeto ya esta creado" }
        val id = ++idActual
        objeto.id = id
        memoria[id] = objeto
    }

    fun encontrarId(objeto: T): Int {
        return objeto.id ?: throw RepositorioException.NotFoudException("Objeto sin id asignado")
    }

    fun delete(objeto: T) {
        val id = encontrarId(objeto)
        memoria.remove(id)
    }

    fun update(objeto: T) {
        val id = encontrarId(objeto)
        memoria[id] = objeto
    }

    fun getById(id: Int): T? {
        return memoria[id]
    }

    fun search(value: String): List<T> {
        return memoria.values.filter { searcher.matches(it, value) }
    }
}

object Repositorios {
    val usuario = Repositorio<Usuario>(
        searcher = UsuarioSearcher,
    )
    val plato = Repositorio<Plato>(
        searcher = PlatoSearcher,
    )
    val local = Repositorio<Local>(
        searcher = LocalSearcher,
    )
    val delivery = Repositorio<Delivery>(
        searcher = DeliverySearcher
    )
    val ingrediente = Repositorio<Ingrediente>(
        searcher = IngredienteSearcher,
    )
    val cupon = Repositorio<Cupon>(
        searcher = CuponSearcher,
    )
    
}
