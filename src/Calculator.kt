fun main() {
    print("Введите первое число, знак операции и второе число через пробел: ")
    val input = readln().split(" ")

    if (input.size < 3) {
        println("Неверный формат ввода!")
        return
    }

    val firstNumber = input[0].toDoubleOrNull()
    val symbol = input[1]
    val secondNumber = input[2].toDoubleOrNull()

    if (firstNumber == null || secondNumber == null) {
        println("Ошибка при преобразовании чисел!")
        return
    }

    var result = 0.0

    when (symbol) {
        "+" -> result = firstNumber + secondNumber
        "-" -> result = firstNumber - secondNumber
        "*" -> result = firstNumber * secondNumber
        "/" -> {
            if (secondNumber != 0.0) {
                result = firstNumber / secondNumber
            } else {
                println("Ошибка: деление на ноль!")
                return
            }
        }
        else -> {
            println("Неизвестная операция: $symbol")
            return
        }
    }

    println("Результат: $firstNumber $symbol $secondNumber = $result")
}