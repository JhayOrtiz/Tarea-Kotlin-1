fun main ()
{
    val lista = listOf(1,2,3,4,5)
    println(lista)


    val mutable =mutableListOf("java","Kotlin")
    mutable.add("php")
    println(mutable)

    val mapa= mapOf("nombre" to "Jose","Apellido" to " Ortiz")
    println(mapa["nombre"])

    // funciones operacionales

    val pares = lista.filter { it % 2 ==0 }
    val dobles  = lista.map { it * 2 }
    val suma  = lista.reduce { a,b -> a+b}
    val mayores = lista.filter { it > 3 }.map{it * 10 }
    println("Pares: $pares")
    println("Dobles: $dobles")
    println("suma: $suma")
    println("Mayores: $mayores")





}