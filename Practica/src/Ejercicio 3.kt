class Bus {
    var numeroRuta = 0
    var capacidad = 0
    var conductor = ""

    fun iniciarRuta(){
        println(" Numero de Ruta $numeroRuta, Capacidad $capacidad, Conductor: $conductor")
    }
}

fun main (){
    val bus = Bus()
    bus.numeroRuta = 105
    bus.capacidad = 50
    bus.conductor = "Jack"
    bus.iniciarRuta()

    bus.numeroRuta = 119
    bus.capacidad = 60
    bus.conductor = "Jaime"
    bus.iniciarRuta()
}