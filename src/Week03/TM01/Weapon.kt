package oop_001_ataraxiaaria.week01.Week03.TM01

class Weapon(val name: String, initialDamage: Int = 0) {
    var damage: Int = 0
        set(value) {
            if (value < 0) {
                println("Peringatan: Damage tidak boleh negatif!")
            } else if (value > 1000) {
                field = 1000
            } else {
                field = value
            }
        }

    val tier: String
        get() = when {
            damage > 800 -> "Legendary"
            damage > 500 -> "Epic"
            else -> "Common"
        }

    init {
        damage = initialDamage
    }
}