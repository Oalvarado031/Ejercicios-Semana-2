class Estudiante {
    var nombre = ""
    var carnet = 0
    var carrera = ""
    var year = 0

    fun mostrarDatos(){
        println("Nombre: $nombre, Carnet: $carnet, Carrera: $carrera, Año: $year")
    }
}

fun main() {
    val estudiante = Estudiante()

    estudiante.nombre = "Jack"
    estudiante.carnet = 121342
    estudiante.carrera = "Ingenieria en Sistemas"
    estudiante.year = 2020

    estudiante.mostrarDatos()

    estudiante.nombre = "Juan"
    estudiante.carnet = 2839123
    estudiante.carrera = "Medicina"
    estudiante.year = 2022

    estudiante.mostrarDatos()

    estudiante.nombre = "Luis"
    estudiante.carnet = 82139
    estudiante.carrera = "Ingenieria Indusrial"
    estudiante.year = 2020

    estudiante.mostrarDatos()

}