package oop_001_ataraxiaaria.week01.oop_00000148140_AtaraxiaAriaWicaksono.week01

fun main(args: Array<String>) {
    val radius = 7.0
    val pi = 3.14

    val area = pi * radius * radius

    println("Radius: $radius, Area: $area")

    checkSize(area)
}

fun checkSize(area: Double) {
    if (area > 100) {
        println("This is a Big Circle")
    } else {
        println("This is a Small Circle")
    }
}