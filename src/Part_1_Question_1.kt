fun main() {
    val firstArgType = whoAmI("Me")
    println("Type: $firstArgType")

    val secondArgType = whoAmI(1024)
    println("Type: $secondArgType")

    val thirdArgType = whoAmI(3423.34f)
    println("Type: $thirdArgType")

    val fourthArgType = whoAmI(324.34535434)
    println("Type: $fourthArgType")

    val fifthArgType = whoAmI(9)
    println("Type: $fifthArgType")
}

fun whoAmI(name: Any): String {
    return when (name) {
        is Short -> "Short"
        is Int -> "Int"
        is Float -> "Float"
        is Double -> "Double"
        is String -> "String"
        else -> "Unknown"
    }
}