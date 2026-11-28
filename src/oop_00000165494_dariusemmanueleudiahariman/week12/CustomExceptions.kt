package oop_00000165494_dariusemmanueleudiahariman.week12

class InsufficientFundsException (
    val amount: Double,
    val balance: Double
) : Exception("Attempted $amount, balance: $balance")