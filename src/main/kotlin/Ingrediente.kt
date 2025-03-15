package ar.edu.unsam.algo2

enum class GrupoAlimenticio {
    CEREALES_Y_TUBERCULOS,
    AZUCARES_Y_DULCES,
    LACTEOS,
    FRUTAS_Y_VERDURAS,
    GRASAS_Y_ACEITES,
    PROTEINAS
}

class Ingrediente(
    nombre: String,
    costoMercado: Int = 0,
    grupoAlimenticio: GrupoAlimenticio,
    esOrigenAnimal: Boolean
) {

    fun  precio (): Int {return costoMercado};

}