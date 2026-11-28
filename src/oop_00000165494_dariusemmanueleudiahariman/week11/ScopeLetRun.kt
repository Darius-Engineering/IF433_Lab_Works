package oop_00000165494_dariusemmanueleudiahariman.week11

fun main() {
    println("=== TEST LET FUNCTIONS ===")
    val name: String? = "Alexander"

    val length = name?.let {
        println("Nama terdeteksi: $it")
        it.length
    }
    println("Panjang nama: $length")
}