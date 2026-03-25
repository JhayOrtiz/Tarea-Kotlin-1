data class Contacto(
    val nombre: String,
    val telefono: String?,
    val email: String?
)

val directorio: Map<String, Contacto?> = mapOf(
    "1" to Contacto("Carlos", "53461308", "Carloss@gmail.com"),
    "2" to Contacto("Jose", null, "josec@gmail.com"),
    "3" to Contacto("Clark", "51504394", null),
    "4" to null
)

fun buscarContacto(id: String): Contacto? {
    return directorio[id]
}

fun main() {
    val idBuscado = "2"

    val contacto = buscarContacto(idBuscado)

    contacto?.let {
        println("Nombre: ${it.nombre}")
        println("Teléfono: ${it.telefono ?: "No disponible"}")
        println("Email: ${it.email ?: "No disponible"}")
    } ?: println("Contacto no encontrado")
}