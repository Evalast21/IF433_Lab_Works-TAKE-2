package oop_001_ataraxiaaria.week01.Week03.TM01

fun main() {
    val w = Weapon("Excalibur")
    w.damage = -50
    w.damage = 9999
    println("Weapon: ${w.name}, Damage: ${w.damage}, Tier: ${w.tier}")

    val player = Player("Rien")
    player.addXp(50)
    player.addXp(60)
}