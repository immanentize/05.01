import java.lang.NumberFormatException

// Класс Точка
class Point(x: Double, y: Double) {
    private val coordX = x
    private val coordY = y

    fun getX() = coordX
    fun getY() = coordY
}

class Triangle(p1: Point, p2: Point, p3: Point) {

    private val a = p1
    private val b = p2
    private val c = p3

    fun area(p1: Point, p2: Point, p3: Point): Double {
        return kotlin.math.abs(
            (p1.getX() * (p2.getY() - p3.getY())
                    + p2.getX() * (p3.getY() - p1.getY())
                    + p3.getX() * (p1.getY() - p2.getY())) / 2.0
        )
    }

    fun isInside(point: Point): Boolean {
        val mainArea = area(a, b, c)

        val a1 = area(point, b, c)
        val a2 = area(a, point, c)
        val a3 = area(a, b, point)

        return kotlin.math.abs(mainArea - (a1 + a2 + a3)) < 0.000001
    }
}

fun inputCoord(name: String): Double {
    while (true) {
        print("Введите $name: ")
        val input = readLine()

        try {
            return input!!.toDouble()
        } catch (e: NumberFormatException) {
            println("Ошибка! Введите число заново.")
        }
    }
}

fun main() {

    println("Введите координаты треугольника:")

    println("Точка A")
    val ax = inputCoord("Ax")
    val ay = inputCoord("Ay")

    println("Точка B")
    val bx = inputCoord("Bx")
    val by = inputCoord("By")

    println("Точка C")
    val cx = inputCoord("Cx")
    val cy = inputCoord("Cy")

    val triangle = Triangle(
        Point(ax, ay),
        Point(bx, by),
        Point(cx, cy)
    )

    println("Введите координаты проверяемой точки:")
    val px = inputCoord("Px")
    val py = inputCoord("Py")

    val point = Point(px, py)

    if (triangle.isInside(point)) {
        println("Точка находится ВНУТРИ треугольника")
    } else {
        println("Точка находится ВНЕ треугольника")
    }
}