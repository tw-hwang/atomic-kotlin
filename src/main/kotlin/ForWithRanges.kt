fun main() {
    showRanges(1..5)
    showRanges(0 until 5)
    showRanges(5 downTo 0)
    showRanges(0..9 step 2)
    showRanges(0 until 13 step 3)
    showRanges(17 downTo 0 step 4)
}

fun showRanges(r: IntProgression) {
    for (i in r) {
        print("$i ")
    }
    println()
}