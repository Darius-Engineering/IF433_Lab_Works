package oop_00000165494_dariusemmanueleudiahariman.week10

fun main() {
    val coinRepo = WalletRepository<Coin>()
    coinRepo.add(Coin("BTC", 10.0))
    coinRepo.add(Coin("ETH", 12.5))
    coinRepo.add(Coin("USDT", 15.0))

    val response = ApiResponse("200 OK", coinRepo.getAll())
    println(response.status)
    response.data.forEach { println(it) }

    val txRepo = WalletRepository<Transaction>()
    txRepo.add(Transaction("ETH", 10.0))
    txRepo.add(Transaction("USDT", 10.0))
    txRepo.add(Transaction("ETH", 12.5))

    println("\n=== TESTING TRANSACTION ===")
    println("NOTICE: NOT A PART OF THE 'TUGAS MANDIRI' STEPS, USE TO TEST WHETHER OR NOT ADDING INT THE TRANSACTION WORKED (Darius, 00000165494)")
    val tResponse = ApiResponse("200 OK", txRepo.getAll())
    println(tResponse.status)
    tResponse.data.forEach { println(it) }
    //CP20 tested, status response printed, coin also prints, and transaction is successfully added
}