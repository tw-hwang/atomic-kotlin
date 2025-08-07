fun main() {
    val printWord = printWord("W")
    printWord()
}

fun printWord(w: String): () -> Unit = {
    print(w)
}