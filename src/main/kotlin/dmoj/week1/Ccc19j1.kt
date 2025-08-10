package dmoj.week1

/**
 * 요구사항
 * 1. 점수는 3점, 2점, 1점으로 구분된다.
 * 2. 입력 조건: 첫 3줄은 Apple팀의 3점, 2점, 1점의 개수. 다음 3줄은 Banana팀의 3점, 2점, 1점의 개수
 * 3. 입력된 숫자는 0에서 100까지의 정수
 * 4. 출력 조건: Apple팀의 점수가 Banana팀보다 크면 A, Apple팀의 점수가 Banana팀보다 작으면 B, 두 팀의 점수가 같으면 T
 */
fun main() {
    val input = System.`in`.bufferedReader();
    val out = System.out.bufferedWriter();

    val numberOfThreePointOfApple = input.readLine().toInt()
    validateInputNumberRange(numberOfThreePointOfApple)
    val numberOfTwoPointOfApple = input.readLine().toInt()
    validateInputNumberRange(numberOfTwoPointOfApple)
    val numberOfOnePointOfApple = input.readLine().toInt()
    validateInputNumberRange(numberOfOnePointOfApple)
    val numberOfThreePointOfBanana = input.readLine().toInt()
    validateInputNumberRange(numberOfThreePointOfBanana)
    val numberOfTwoPointOfBanana = input.readLine().toInt()
    validateInputNumberRange(numberOfTwoPointOfBanana)
    val numberOfOnePointOfBanana = input.readLine().toInt()
    validateInputNumberRange(numberOfOnePointOfBanana)

    val scoreOfApple =
        (numberOfThreePointOfApple * 3) + (numberOfTwoPointOfApple * 2) + (numberOfOnePointOfApple * 1)
    val scoreOfBanana =
        (numberOfThreePointOfBanana * 3) + (numberOfTwoPointOfBanana * 2) + (numberOfOnePointOfBanana * 1)

    if (scoreOfApple > scoreOfBanana) {
        out.write("A")
    } else if (scoreOfApple < scoreOfBanana) {
        out.write("B")
    } else {
        out.write("T")
    }
    out.flush()
}

fun validateInputNumberRange(number: Int) {
    if (number in 101..-1) {
        throw IllegalArgumentException("입력된 숫자는 0이상 100이하여야 합니다.")
    }
}