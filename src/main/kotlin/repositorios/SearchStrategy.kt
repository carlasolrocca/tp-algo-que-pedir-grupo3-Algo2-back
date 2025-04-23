package ar.edu.unsam.algo2.repositorios

import ar.edu.unsam.algo2.*

interface SearchStrategy<T: TipoRepositorio> {
    fun matches(objeto: T, value: String): Boolean
}

object UsuarioSearcher : SearchStrategy<Usuario> {
    override fun matches(objeto: Usuario, value: String): Boolean {
        return objeto.nombre.contains(value, ignoreCase = true) ||
                objeto.apellido.contains(value, ignoreCase = true) ||
                objeto.username == value
    }
}

object LocalSearcher: SearchStrategy<Local> {
    override fun matches(objeto: Local, value: String): Boolean {
        return objeto.nombre.contains(value, ignoreCase = true) ||
                objeto.direccion.calle == value;
    }
}

object DeliverySearcher: SearchStrategy<Delivery> {
    override fun matches(objeto: Delivery, value: String): Boolean {
        return objeto.username.startsWith(value)
    }
}

object IngredienteSearcher: SearchStrategy<Ingrediente> {
    override fun matches(objeto: Ingrediente, value: String): Boolean {
        return objeto.nombre == value;
    }
}

object PlatoSearcher: SearchStrategy<Plato> {
    override fun matches(objeto: Plato, value: String): Boolean {
        return objeto.descripcion.contains(value, ignoreCase = true) ||
                objeto.nombre.contains(value, ignoreCase = true) ||
                objeto.local.nombre.contains(value, ignoreCase = true) ||
                objeto.local.direccion.calle == value;
    }
}

/* Falta la clase Cupon
object CuponSearcher: SearchStrategy<Local> {
    override fun matches(objeto: Local, value: String): Boolean {
        return objeto.nombre.contains(value, ignoreCase = true) ||
                objeto.direccion.calle == value;
    }
}
 */