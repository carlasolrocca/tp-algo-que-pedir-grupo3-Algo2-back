package ar.edu.unsam.algo2

import ar.edu.unsam.algo2.repositorios.MemoriaUsuario
import ar.edu.unsam.algo2.repositorios.Repositorios
import io.kotest.core.spec.IsolationMode
import io.kotest.core.spec.style.DescribeSpec
import io.kotest.matchers.collections.shouldContain

class RepositiorioSpec: DescribeSpec({
    isolationMode = IsolationMode.InstancePerTest
    describe("metodos compartidos del Repositorio") {

        val repositorioUsuario = Repositorios.usuario()

        it("Crear nueva entrada"){
            val usuarioNuevo = Usuario()
            repositorioUsuario.create(usuarioNuevo)
            MemoriaUsuario.memoria.values.shouldContain(usuarioNuevo)
        }
    }
})