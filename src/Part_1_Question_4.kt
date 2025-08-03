fun main() {
    val names = arrayOf("Nimal", "Amal", "Kamal", "Bimal", "Sunimal")

    for ((index, name) in names.withIndex()) {
        println("[$index] -> $name")
    }
}