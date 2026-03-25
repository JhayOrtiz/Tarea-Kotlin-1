fun main ()
{

    val nota = 85

    val resultado = if (nota >= 60) " aprobado" else " Reprobado "
            println ("$resultado")

    val letra = when {
        nota >= 90 -> "A"
        nota >= 80 -> "B"
        nota >= 70 -> "C"
        nota >= 60 -> "D"
        else -> "F"
     }
    println ("Calificacion $letra")

}
