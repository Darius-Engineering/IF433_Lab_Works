package oop_00000165494_dariusemmanueleudiahariman.week09

fun main() {
    val tradeHistory = listOf(
        TradeLog("BTCUSDT", "LONG", 20, 15.5, "CLOSED"),
        TradeLog("ETHUSDT", "SHORT", 10, -5.2, "CLOSED"),
        TradeLog("BTCUSDT", "SHORT", 15, 8.3, "CLOSED"),
        TradeLog("ETHUSDT", "LONG", 25, 22.1, "CLOSED"),
        TradeLog("SOLUSDT", "LONG", 10, -12.7, "CLOSED"),
        TradeLog("BTCUSDT", "LONG", 20, 4.0, "OPEN")
        )

    // 1st Pipeline
    val closedTrades = tradeHistory.filter { it.status == "CLOSED" }

    // 2nd Pipeline
    val winningTrades = closedTrades.filter { it.roe > 0 }

    // 3rd Pipeline
    val losingTrades = closedTrades.filter { it.roe <= 0 }

    // 4th Pipeline
    val topPerformersString = winningTrades
        .sortedByDescending { it.roe }
        .map{ "WIN [${it.pair} - ${it.position}]: +${it.roe}% ROE (lev: ${it.leverage}x)" }

    //5th Pipeline
    val worstPerformersString = losingTrades
        .sortedBy { it.roe }
        .map { "LOSS [${it.pair} - ${it.position}]: ${it.roe}% ROE (lev: ${it.leverage}x)" }

    //additional pipeline
    val uniquePairs = tradeHistory
        .map { it.pair }
        .toSet()

    //main dashboard
    println("=== CRYPTO TRADING DASHBOARD ===")
    topPerformersString.forEach { println(it) }
    worstPerformersString.forEach { println(it) }
    println("Unique Pairs: ${uniquePairs}")
    //CP20 tested, output is as required
    //Rerun test for CP20, output is now correct with the uniquepairs showing
}