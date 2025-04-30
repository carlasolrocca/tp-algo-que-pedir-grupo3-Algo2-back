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
    val memoria: MutableSet<T> = mutableSetOf<T>()

    fun create(objeto: T) {
        // Lanza una excepcion del tipo IllegalArgumentException si no cumple la condicion
        require(objeto.id == null) { "El objeto ya esta creado" }
        val id = ++idActual
        objeto.id = id
        memoria.add(objeto)
    }

    fun delete(objeto: T) {
        memoria.remove(objeto)
    }

    fun update(objeto: T) {
        val objetoAActualizar = memoria.find { it.id == objeto.id }
        if (objetoAActualizar == null) {
            throw RepositorioException.NotFoudException("No se encontró un objeto con id ${objeto.id}")
        }
        memoria.remove(objetoAActualizar)
        memoria.add(objeto)
    }

    fun getById(id: Int): T {
        return memoria.find { it.id == id }
            ?: throw RepositorioException.NotFoudException("No se encontró un objeto con id $id")
    }

    fun search(value: String): List<T> {
        return memoria.filter { searcher.matches(it, value) }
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
