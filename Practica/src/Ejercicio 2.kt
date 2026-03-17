data class Producto(
    val nombre: String,
    val precio: Int,
    val cantidad: Int,
) {
    fun producto():String {
        return "$nombre, Precio: $precio, Cantidad: $cantidad"
    }
}

fun main(args: Array<String>) {
    val prd1 = Producto(
        nombre = "Arroz",
        precio = 12,
        cantidad = 12
    )
    println(prd1.producto())

    val prd2 = Producto(
        nombre = "Frijoles",
        precio = 5,
        cantidad = 80
    )
    println(prd2.producto())

    val prd3 = Producto(
        nombre = "Azucar",
        precio = 6,
        cantidad = 20
    )
    println(prd3.producto())

    val prd4 = Producto(
        nombre = "Aceite",
        precio = 20,
        cantidad = 10
    )
    println(prd4.producto())

    val prd5 = Producto(
        nombre = "Jabon",
        precio = 8,
        cantidad = 4
    )
    println(prd5.producto())

}