fun main() {
    println("Введите строку для анализа")
    val input = readlnOrNull() ?: ""

    if (input.isEmpty()) {
        println("Введена пустая строка")
        return
    }
    val charCount = mutableMapOf<Char, Int>()

    for (char in input) {
        val currentCount = charCount[char] ?: 0
        charCount[char] = currentCount + 1
    }

val sortedChars = charCount.keys.sorted()

    println("\nРезультат:")
    for (char in sortedChars) {
        val count = charCount[char] ?: 0
        println("$char - $count")
    }
}