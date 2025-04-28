package ar.edu.unsam.algo2

import java.time.LocalDate

/*Como LocalDate.now() es un metodo que no se puede mockear directamente por cuestiones
 de seguridad, se crea un objeto que instancie la fecha de Hoy y al ser algo hecho a mano
 sí se puede modificar en un mock y pedirle que devuelva otra cosa*/

/*Todas las fechas en Cupon utilizan este objeto*/
object DateProvider {
    fun today(): LocalDate = LocalDate.now()
}