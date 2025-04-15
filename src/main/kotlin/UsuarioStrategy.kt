package ar.edu.unsam.algo2

interface UsuarioStrategy {
    fun aceptaPlato(usuario: Usuario, plato: Plato) : Boolean
}

class usuarioCombinadoStrategy(var requisitosParticulares: MutableList<UsuarioStrategy> = mutableListOf()) : UsuarioStrategy {
    override fun aceptaPlato(usuario: Usuario, plato: Plato): Boolean {
      return requisitosParticulares.all { it.aceptaPlato(usuario, plato) }
    }
}

class usuarioVeganoStrategy : UsuarioStrategy {
    override fun aceptaPlato(usuario: Usuario, plato: Plato): Boolean {
        return plato.esVegano()
    }
}

class usuarioExquisitoStrategy : UsuarioStrategy {
    override fun aceptaPlato(usuario: Usuario, plato: Plato): Boolean {
        return plato.esdeAutor
    }
}

class usuarioConservadorStrategy : UsuarioStrategy {
    override fun aceptaPlato(usuario: Usuario, plato: Plato): Boolean {
        return usuario.ingredientesPreferidos.containsAll(plato.listaDeIngredientes)
    }
}

class usuarioFielStrategy : UsuarioStrategy {
    val localesPreferidos : MutableSet<Local> = mutableSetOf()

    fun agregarLocalPreferido(local: Local) {
        localesPreferidos.add(local)
    }

    override fun aceptaPlato(usuario: Usuario, plato: Plato): Boolean {
        return localesPreferidos.contains(plato.local)
    }
}

class usuarioMarketingStrategy : UsuarioStrategy {
    override fun aceptaPlato(usuario: Usuario, plato: Plato): Boolean {
        val textoLlamativo = setOf("nutritivo", "bajo en sodio", "sin azucar")
        return textoLlamativo.any { Regex(it, RegexOption.IGNORE_CASE).containsMatchIn(plato.descripcion) }
    }
}

class usuarioImpacienteStrategy : UsuarioStrategy {
    override fun aceptaPlato(usuario: Usuario, plato: Plato): Boolean {
        return usuario.esLocalCercano(plato.local)
    }
}

class usuarioGeneralStrategy : UsuarioStrategy {
    override fun aceptaPlato(usuario: Usuario, plato: Plato) = true;
}

class usuarioCambianteDeEdadStrategy : UsuarioStrategy {
    override fun aceptaPlato(usuario: Usuario, plato: Plato): Boolean {
        val edadPar: Long = usuario.obtenerEdad() % 2
        return if (edadPar.toInt() == 0) {
            usuarioExquisitoStrategy().aceptaPlato(usuario, plato)
        } else {
            usuarioConservadorStrategy().aceptaPlato(usuario, plato)
        }
    }

}