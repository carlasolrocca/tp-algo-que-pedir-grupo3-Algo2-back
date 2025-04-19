package ar.edu.unsam.algo2

import ar.edu.unsam.algo2.repositorios.TipoRepositorio


enum class EnumGrupoAlimenticio {
    CEREALES_Y_TUBERCULOS,
    AZUCARES_Y_DULCES,
    LACTEOS,
    FRUTAS_Y_VERDURAS,
    GRASAS_Y_ACEITES,
    PROTEINAS
}

data class Ingrediente(
    val nombre: String = "Nombre del Ingrediente",
    val costoMercado: Double = 0.0,
    val grupoAlimenticio: EnumGrupoAlimenticio = EnumGrupoAlimenticio.CEREALES_Y_TUBERCULOS,
    val origenAnimal: Boolean = false
) : TipoRepositorio()

