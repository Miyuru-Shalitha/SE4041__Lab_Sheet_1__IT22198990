fun main() {
    val radiusInMeter = 0.3f
    val circumferenceOfCircle = calcCircumference(radiusInMeter)
    val areaOfCircle = calcArea(radiusInMeter)

    println("Circumference: $circumferenceOfCircle m")
    println("Area: $areaOfCircle m^2")
}

const val PI = 3.14f

fun calcCircumference(radiusInMeter: Float): Float = 2 * PI * radiusInMeter

fun calcArea(radiusInMeter: Float): Float = PI * radiusInMeter * radiusInMeter