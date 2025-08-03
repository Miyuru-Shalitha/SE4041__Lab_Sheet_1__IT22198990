fun main() {
    val circle: Shape = Circle(5.0)
    val rectangle: Shape = Rectangle(10.0, 4.0)
    val triangle: Shape = Triangle(6.0, 3.0)

    val shapes = listOf(circle, rectangle, triangle)

    for (shape in shapes) {
        println()
        shape.setup()
        shape.draw()
    }
}

interface Shape {
    fun setup()
    fun draw()
}

class Circle(private val radius: Double) : Shape {
    override fun setup() {
        println("Setup a circle with radius $radius")
    }

    override fun draw() {
        println("Draw a circle with radius $radius")
    }
}

class Rectangle(private val width: Double, private val height: Double) : Shape {
    override fun setup() {
        println("Setup up a rectangle with width $width and height $height")
    }

    override fun draw() {
        println("Draw a rectangle of width $width and height $height")
    }
}

class Triangle(private val base: Double, private val height: Double) : Shape {
    override fun setup() {
        println("Setup a triangle with base $base and height $height")
    }

    override fun draw() {
        println("Draw a triangle with base $base and height $height")
    }
}