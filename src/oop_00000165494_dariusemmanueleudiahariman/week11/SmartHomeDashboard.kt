package oop_00000165494_dariusemmanueleudiahariman.week11

fun main() {
    val homeDevices = mutableListOf<SmartDevice>()
    SmartDevice(name = "Philips WiZ Living Room", category = "Lighting").apply {
        isOnline = true
        powerLoad = 12
    }.also { homeDevices.add(it) }
}