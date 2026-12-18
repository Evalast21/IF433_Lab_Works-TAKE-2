package oop_001_ataraxiaaria.week01.oop_00000148140_AtaraxiaAriaWicaksono.week01._TM2

fun main() {
    val gameTitle = "Elden Ring"
    val price = 599000
    val discount = calculateDiscount(price)
    val finalPrice = price - discount

    printReceipt(title = gameTitle, finalPrice = finalPrice)
}

fun calculateDiscount(price: Int): Int =
    if (price > 500000) (price * 0.2).toInt() else (price * 0.1).toInt()

fun printReceipt(title: String, finalPrice: Int) {
    println("=== STRUK STEAMKW ===")
    println("Judul      : $title")
    println("Harga Akhir: Rp $finalPrice")
}