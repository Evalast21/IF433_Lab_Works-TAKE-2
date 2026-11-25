package oop_001_ataraxiaaria.week01.Week10

data class User(
    var name: String = "",
    var age: Int = 0
)

fun main() {
    val user = User().apply {
        name = "Alex"
        age = 25
    }

    println("Nama: ${user.name}")
    println("Umur: ${user.age}")

    val numbers = mutableListOf(1, 2, 3).also {
        println("Isi list awal: $it")
        it.add(4)
    }

    println("Isi list akhir: $numbers")

    with(user) {
        println("Nama pengguna: $name")
        println("Umur pengguna: $age")
    }
}