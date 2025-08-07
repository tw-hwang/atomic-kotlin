fun main() {
    var sum = 0
    for (i in 1..10) {
        sum = sum + i
    }

    for (i in sum downTo 1) {
        println(i)
    }
}