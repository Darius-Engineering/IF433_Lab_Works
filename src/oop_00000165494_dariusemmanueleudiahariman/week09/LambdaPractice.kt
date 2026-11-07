package oop_00000165494_dariusemmanueleudiahariman.week09

fun main() {
    println("=== TEST LAMBDA ===")
    //explicit
    val sumLambda = { a: Int, b: Int -> a+b}
    println("Hasil Sum: ${sumLambda(5, 10)}")

    val squareImplicit: (Int) -> Int = { it * it }
    println("Hasil Square${squareImplicit(4)}")
}