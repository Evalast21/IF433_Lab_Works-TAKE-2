package oop_001_ataraxiaaria.week01.Week03.TM01

fun main() {
    val e = Employee("Budi")
    e.salary = 5000000
    println("Gaji: ${e.salary}")
    e.increasePerformance()
    println("Pajak yang harus dibayar: ${e.tax}")

    val w = Weapon("Excalibur")
    w.damage = -50
    w.damage = 9999
    println("Weapon: ${w.name}, Damage: ${w.damage}, Tier: ${w.tier}")
}