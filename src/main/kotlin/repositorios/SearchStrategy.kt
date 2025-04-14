package ar.edu.unsam.algo2.repositorios

import ar.edu.unsam.algo2.Usuario

interface SearchStrategy<T> {
    fun matches(objeto: T, value: String): Boolean
}

object UsuarioSearcher : SearchStrategy<Usuario> {
    override fun matches(objeto: Usuario, value: String): Boolean {
        return objeto.nombre.contains(value, ignoreCase = true) ||
                objeto.apellido.contains(value, ignoreCase = true) ||
                objeto.username == value
    }
}