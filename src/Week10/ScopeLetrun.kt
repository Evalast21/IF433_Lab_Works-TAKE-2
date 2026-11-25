package oop_001_ataraxiaaria.week01.Week10

fun main() {
    val name: String? = "Alexander"

    name?.let {
        println("Nama: $it")
        println("Panjang nama: ${it.length}")
    }
}