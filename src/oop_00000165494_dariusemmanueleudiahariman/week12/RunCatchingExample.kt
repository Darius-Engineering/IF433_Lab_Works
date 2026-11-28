package oop_00000165494_dariusemmanueleudiahariman.week12

fun main() {
    println("=== TEST RUN CATCHING ===")
    val result: Result<Int> = runCatching {
        "42X".toInt()
    }
}