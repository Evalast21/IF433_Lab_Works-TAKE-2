package oop_001_ataraxiaaria.week01.oop_00000148140_ataraxiaaria.week08.TM1

sealed class Product {
    data class Electronic(
        val id: String,
        val name: String,
        val warrantyMonths: Int
    ) : Product()

    data class Clothing(
        val id: String,
        val name: String,
        val size: String
    ) : Product()
}