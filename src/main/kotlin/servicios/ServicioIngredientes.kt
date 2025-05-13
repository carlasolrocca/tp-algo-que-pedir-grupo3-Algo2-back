package ar.edu.unsam.algo2.servicios
import ar.edu.unsam.algo2.Ingrediente
import ar.edu.unsam.algo2.RepositorioException
import ar.edu.unsam.algo2.repositorios.Repositorio
import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import com.fasterxml.jackson.module.kotlin.readValue

interface IServiceIngredientes{
    fun getIngredientes() : String
}

data class IngredienteExterno(
    val id: Int?,
    val nombre: String,
    val costo: Double,
    val grupo: String,
    val origenAnimal: Boolean
)

class ServicioIngredientes (val service: IServiceIngredientes, val repositorio: Repositorio<Ingrediente>){

    fun ingredienteExistente(ingrediente:Ingrediente): Boolean{
        val id = ingrediente.id ?: return false
        repositorio.getById(id)
        return true
    }

    fun actualizarRepositorioIngrediente(){
        val ingredientesExternos = service.getIngredientes();

        val ingredientes: List<Ingrediente> = jacksonObjectMapper()
            .readValue(ingredientesExternos)

        try {
            ingredientes.forEach {
                if(ingredienteExistente(it)) {
                    repositorio.update(it)
                } else {
                    repositorio.create(it)
                }
            }
        } catch (e: RepositorioException.NotFoudException) {
            throw e
        }
    }
}