package oop_001_ataraxiaaria.week01.Week10

fun main() {
    println("=== TEST EXTENSION FUNCTIONS ===")

    println("Alex".addGreeting())
    println("Hi".repeatTimes(3))

    val text: String? = null

    println("Apakah null/empty? ${text.isNullOrEmptyCustom()}")
}