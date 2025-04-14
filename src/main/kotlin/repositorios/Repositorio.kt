package ar.edu.unsam.algo2.repositorios

import ar.edu.unsam.algo2.RepositorioException
import ar.edu.unsam.algo2.Usuario

class Repositorio<T>(
    val searcher: SearchStrategy<T>,
    val memoria:Memoria<T>
) {
    fun create (objeto:T){
        val id = memoria.idActual++
        memoria.memoria[id] = objeto
    }

    fun encontrarId(objeto: T): Int {
        return memoria.memoria.entries.find { it.value == objeto }?.key
            ?: throw RepositorioException.NotFoudException("$objeto no encotrado")
    }

    fun delete(objeto:T){
        val id = encontrarId(objeto)
        memoria.memoria.remove(id)
    }

    fun update (objeto:T){
        val id = encontrarId(objeto)
        memoria.memoria[id] = objeto
    }

    fun getbyId(id:Int): T{
        return memoria.memoria[id]
            ?: throw RepositorioException.NotFoudException("id:$id no encotrado")
    }

    fun search (value:String): List<T>{
        return memoria.memoria.values.filter { searcher.matches(it, value) }
    }
}

object Repositorios {
    fun usuario() = Repositorio<Usuario>(
        searcher = UsuarioSearcher,
        memoria = MemoriaUsuario
    )
}
