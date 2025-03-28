package ar.edu.unsam.algo2

interface UsuarioStrategy {
    fun aceptaPlato(usuario: Usuario, plato: Plato) : Boolean
}

class usuarioVeganoStrategy : UsuarioStrategy {
    override fun aceptaPlato(usuario: Usuario, plato: Plato): Boolean {
        return plato.esVegano()
    }
}

class usuarioExquisitoStrategy : UsuarioStrategy {
    override fun aceptaPlato(usuario: Usuario, plato: Plato): Boolean {
        return plato is PlatoDeAutor
    }
}

class usuarioConservadorStrategy : UsuarioStrategy {
    override fun aceptaPlato(usuario: Usuario, plato: Plato): Boolean {
        return usuario.ingredientesPreferidos.containsAll(plato.listaDeIngredientes)
    }
}

class usuarioFielStrategy : UsuarioStrategy {
    val localesPreferidos : MutableSet<Local> = mutableSetOf()
    override fun aceptaPlato(usuario: Usuario, plato: Plato): Boolean {
        return localesPreferidos.contains(plato.local)
    }
}

class usuarioMarketingStrategy : UsuarioStrategy {
    override fun aceptaPlato(usuario: Usuario, plato: Plato): Boolean {
        var textoLlamativo : MutableSet<String> = mutableSetOf("nutritivo", "bajo en sodio", "sin azucar")
        for(texto in textoLlamativo){
            if(plato.descripcion.contains(texto)) return true
        }
        return false
    }
}

class usuarioImpacienteStrategy : UsuarioStrategy {
    override fun aceptaPlato(usuario: Usuario, plato: Plato): Boolean {
        return usuario.esLocalCercano(plato.local)
    }
}
