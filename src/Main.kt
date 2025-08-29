//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    imprimirNombre()
    println("Cantidad de elementos:")
    var n: Int = readLine()!!.toInt()
    fibonacci(n)

    println("Valor para calcular el factorial:")
    n= readLine()!!.toInt()
    var fac:Int =factorial(n)
    println("El factorial de: ${fac}")

    println("Cantidad de elementos de la serie")
    var nn: Int = readLine()!!.toInt()
    }
//Declaracionn simple de procedimiento
fun imprimirNombre() {
    println("Mi nombre es Shanel Gallardo Segovia")
    println("Procedimiento Basico")

}
//Declarar procedimientos que recibe un parametro
fun fibonacci(n: Int) {
    var sem1:Int = 0
    var sem2:Int = 1
    var sem3:Int = 1
    for (i in 1..n) {
        println("Serie [${i}] : ${sem1}")
        sem1 = sem2
        sem2 = sem3
        sem3 = sem1 + sem2
    }
    println("Procedimiento con un parametro")
}
    //Declarar funcion que recibe un parametro y devuelve un valor entero
    fun factorial(n: Int): Int {
        var fac: Int=1;
        for (i in 1..n) {
            fac = fac * i
        }
        return fac
        println("Funcion con un parametro")
    }
    fun fibonacciArray(n: Int): IntArray {
        var result: IntArray = IntArray(n)
        result[0] = 0
        result[1] = 1
        for (i in 1..n) {
            result[i]=result[i-1]+result[i-2]
        }
        return result
    }
