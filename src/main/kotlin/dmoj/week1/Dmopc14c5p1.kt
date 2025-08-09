package dmoj.week1

import java.text.DecimalFormat

fun main() {
    val input = System.`in`.bufferedReader();
    val out = System.out.bufferedWriter();

    val r = input.readLine().toInt()
    val h = input.readLine().toInt()

    if (r in 101..0 || h in 101..0) {
        throw IllegalArgumentException("입력된 값은 1이상 100이하여야 합니다")
    }

    val volume = (Math.PI * r * r * h) / 3
    val decimalFormat = DecimalFormat("#.##")
    val formattedVolume = decimalFormat.format(volume)

    out.write("$formattedVolume")
    out.flush()
}