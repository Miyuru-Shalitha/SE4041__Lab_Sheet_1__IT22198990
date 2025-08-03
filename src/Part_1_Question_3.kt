fun main() {
    greetings("Nimal", 18)
    println()
    greetings("Kimal", 17)
}

fun greetings(name: String, age: Int) {
    println("Welcome $name!")

    if (age >= 18) {
        println("You are eligible for applying for a driving license :)")
    } else {
        println("Sorry, you are not eligible for applying for a driving license! :(")
    }
}