package oop_00000165494_dariusemmanueleudiahariman.week12

fun dispenseKibble(requestedGram: Int, availableGram: Int, isJammed: Boolean): Int {
    require(requestedGram > 0) {
        "Porsi kibble harus lebih dari 0 gr"
    }

    if (isJammed) {
        throw DispenserJamException()
    }
    if (requestedGram > availableGram) {
        throw FoodEmptyException(requestedGram, availableGram)
    } else {
        println("Kibble berhasil dikeluarkan!")
        return availableGram - requestedGram
    }
}

fun main() {
    var currentKibbleStock = 50

    println("\n=== JM 1 ===")
    try {
        dispenseKibble(requestedGram = 80, availableGram = currentKibbleStock, isJammed = false)
    } catch (e: DispenserJamException) {
        println("Dispenser is Jammed. ${e.message}")
    } catch (e: FoodEmptyException) {
        println("Dispenser is Empty. ${e.message}")
    } catch (e: Exception) {
        println("Error.")
    } finally {
        println("Siklus pengecekan dispenser pagi selesai.")
    }

    println("\n=== JM 2 ===")
    runCatching { dispenseKibble(requestedGram = 30, availableGram = 1000, isJammed = false) }.onSuccess { newStock ->
    currentKibbleStock = newStock
    println("Makan sore sukses! Sisa stok kibble: $currentKibbleStock gr")
    }.onFailure { error ->
        println("Peringatan ke Pemilik: ${error.message}")
    }
}

//test run finished CP20