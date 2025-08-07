fun main() {
    val values = 1..3
    for (v in values) {
        println(v)
    }

    if (2 in values) {
        println("values has 2")
    }
}