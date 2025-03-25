package ar.edu.unsam.algo2

class Pedido(
    var cliente: Usuario,
    var local : Local,
    var delivery : Delivery,
    var platosDelPedido: MutableSet<Plato> = mutableSetOf<Plato>()
){}