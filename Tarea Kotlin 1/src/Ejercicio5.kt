data class Producto(
    val id: Int,
    val nombre: String,
    val precio: Double,
    var stock: Int
)

sealed class OpInventario {
    data class Exito(val datos: Any?) : OpInventario()
    data class Error(val mensaje: String) : OpInventario()
    object SinStock : OpInventario()
}


val inventario = mutableListOf<Producto>()


fun agregarProducto(producto: Producto): OpInventario {
    if (inventario.any { it.id == producto.id }) {
        return OpInventario.Error("El producto ya existe")
    }
    inventario.add(producto)
    return OpInventario.Exito(producto)
}

fun buscarPorId(id: Int): Producto? {
    return inventario.find { it.id == id }
}

fun actualizarStock(id: Int, cantidad: Int): OpInventario {
    val producto = buscarPorId(id) ?: return OpInventario.Error("Producto no encontrado")

    if (producto.stock + cantidad < 0) {
        return OpInventario.SinStock
    }

    producto.stock += cantidad
    return OpInventario.Exito(producto)
}

fun listarDisponibles(): List<Producto> {
    return inventario.filter { it.stock > 0 }
}


fun List<Producto>.valorTotal(): Double {
    return this.sumOf { it.precio * it.stock }
}

fun List<Producto>.buscarPorNombre(query: String): List<Producto> {
    return this.filter {
        it.nombre.contains(query, ignoreCase = true)
    }
}

fun main() {

    // Agregar productos
    agregarProducto(Producto(1, "Mouse", 50.0, 10))
    agregarProducto(Producto(2, "Teclado", 100.0, 5))
    agregarProducto(Producto(3, "Monitor", 800.0, 2))
    agregarProducto(Producto(4, "Laptop", 5000.0, 1))
    agregarProducto(Producto(5, "USB", 25.0, 20))

    // Buscar producto
    val producto = buscarPorId(3)
    println("Buscado: $producto")

    // Actualizar stock
    println(actualizarStock(3, -1)) // resta stock

    // Listar disponibles
    val disponibles = listarDisponibles()
    println("Disponibles: $disponibles")

    // Buscar por nombre
    val busqueda = inventario.buscarPorNombre("lap")
    println("Búsqueda: $busqueda")

    // Valor total inventario
    val total = inventario.valorTotal()
    println("Valor total inventario: $total")
}