fun IMC(a: Double , b: Double) = a / (b * b)

fun main (){
    val peso: Double = 80.0// Coloque su peso en KG
    val altura : Double = 1.70 // Coloque su altura en MT
    val imc = IMC(peso, altura)

    println("Su Indice De Masa Corporal es de = ${String.format("%.2f", imc)}")

    val categoria = when {
        imc < 18.5 -> "Bajo peso"
        imc < 25 -> "Normal"
        imc < 30 -> "Sobrepeso"
        else -> "Obesidad"
    }
    println("Usted entra en la categoría: $categoria")
}