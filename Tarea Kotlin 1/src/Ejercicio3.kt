data class Estudiante(
    val nombre: String,
    val grado: Int,
    val notas: List<Double>
) {
    val promedio: Double
        get() = notas.average()
}

fun main() {

    val estudiantes = listOf(
        Estudiante("Carlos", 1, listOf(80.0, 75.0, 90.0)),
        Estudiante("Clark", 5, listOf(60.0, 65.0, 70.0)),
        Estudiante("ManolO", 3, listOf(85.0, 90.0, 88.0)),
        Estudiante("Camila", 7, listOf(70.0, 72.0, 68.0)),
        Estudiante("Luis", 1, listOf(95.0, 92.0, 96.0))
    )

    val aprobados = estudiantes.filter { it.promedio >= 70.0 }

    val ordenados = aprobados.sortedByDescending { it.promedio }

    val top3 = ordenados.take(3)

    println("Top 3 estudiantes:")
    top3.forEach {
        println("${it.nombre} - ${String.format("%.1f", it.promedio)}")
    }
}