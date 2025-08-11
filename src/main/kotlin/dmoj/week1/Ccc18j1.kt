package dmoj.week1

/**
 * 요구사항
 * 1. 입력된 4자리 숫자가 아래 조건을 만족한다면 ignore, 만족하지 않는다면 answer를 출력한다
 * 2. 텔레마케터 번호 조건: 첫번째 숫자가 8 또는 9, 두번째 세번째 숫자는 같은 숫자, 세번째 숫자는 8 또는 9
 */
fun main() {
    val input = System.`in`.bufferedReader();
    val out = System.out.bufferedWriter();

    val firstNumber = input.readLine().toInt()
    val secondNumber = input.readLine().toInt()
    val thirdNumber = input.readLine().toInt()
    val fourthNumber = input.readLine().toInt()
    var isMarketerNumber = true

    isMarketerNumber = isEightOrNine(firstNumber)
    if (!isMarketerNumber) {
        out.write("answer")
        out.flush()
        return
    }

    isMarketerNumber = isEightOrNine(fourthNumber)
    if (!isMarketerNumber) {
        out.write("answer")
        out.flush()
        return
    }

    isMarketerNumber = validateSameNumber(secondNumber, thirdNumber)
    if (!isMarketerNumber) {
        out.write("answer")
        out.flush()
        return
    }

    out.write("ignore")
    out.flush()
}

private fun isEightOrNine(number: Int): Boolean {
    return number == 8 || number == 9
}

private fun validateSameNumber(number1: Int, number2: Int): Boolean {
    return number1 == number2
}
