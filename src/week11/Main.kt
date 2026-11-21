package oop_001_ataraxiaaria.week01.week11

import oop_001_ataraxiaaria.week01.week11.Latihan_C.PairBox

fun main() {
    println("=== TEST GENERIC CLASS ===")
    val itemPrice = PairBox("Bitcoin", 65000)
    println("Aseet: ${itemPrice.key}, Harga: ${itemPrice.value} USD")
    val intBox = Box(100)
    val stringBox = Box("Generics in Kotlin")

    println("Isi intBox: $intBox.value")
    println("Isi stringBox: $stringBox.value")
}