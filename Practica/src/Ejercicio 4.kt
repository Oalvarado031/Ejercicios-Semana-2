open class Empleado(
    private var nombre: String = "",
    private var salario: Int = 0,
) {
    fun saludar():String{
        return  "Hola mi nombres " + "$nombre y gano $salario"
    }
}

class Programador(nombre: String, salario: Int, var lenguaje:String):Empleado(nombre, salario){
}

fun main(args: Array<String>) {
    val empleado = Programador(nombre="Jose",salario= 30000, lenguaje = "Kotlin")
    println(empleado.saludar())
}

