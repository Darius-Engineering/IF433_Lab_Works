package oop_00000165494_dariusemmanueleudiahariman.week10

class WalletRepository<T> {
    private val items = mutableListOf<T>()
    fun add(item: T){
        items.add(item)
    }
    fun getAll(): List<T> {
        return items
    }

    fun FindByName(name: String): T? {
        return items.find { item ->
            item is Coin && item.name.equals(name, ignoreCase = true)
        }
    }
}