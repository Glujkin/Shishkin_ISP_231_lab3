fun main() {
    for (i in 1..5) {
        println("Шаг: $i")
    }

    val fruits = listOf("apple", "banana", "cherry")
    for (fruit in fruits) {
        println("Фрукт: $fruit")
    }

    val text = "Hello World Kotlin Programming"
    val words = text.split(" ")
    println("Разделенные слова: $words")

    for (word in words) {
        println("Слово: $word")
    }

    val data = "apple,banana,orange"
    val fruitsList = data.split(",")

    for (i in fruitsList.indices) {
        println("Фрукт $i: ${fruitsList[i]}")
    }

    print("Введите числа через пробел: ")
    val input = readln()
    val numbers = input.split(" ")
    var sum = 0

    for (numStr in numbers) {
        val num = numStr.toIntOrNull()
        if (num != null) {
            sum += num
        }
    }

    println("Сумма чисел: $sum")
}