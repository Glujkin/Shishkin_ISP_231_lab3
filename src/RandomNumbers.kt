import kotlin.random.Random

fun main() {
    val randomInt = Random.nextInt()
    println("Случайное целое число: $randomInt")

    val randomDouble = Random.nextDouble()
    println("Случайное дробное число: $randomDouble")

    val randomInRange = Random.nextInt(1, 101)
    println("Случайное число от 1 до 100: $randomInRange")

    val dice1 = Random.nextInt(1, 7)
    val dice2 = Random.nextInt(1, 7)
    val sum = dice1 + dice2

    println("Первый кубик: $dice1")
    println("Второй кубик: $dice2")
    println("Сумма: $sum")

    val num1 = Random.nextDouble(0.0, 10.0)
    val num2 = Random.nextDouble(0.0, 10.0)
    val num3 = Random.nextDouble(0.0, 10.0)
    val average = (num1 + num2 + num3) / 3

    println("Число 1: $num1")
    println("Число 2: $num2")
    println("Число 3: $num3")
    println("Среднее: $average")

    println("\nИгра: Угадай число!")
    val secretNumber = Random.nextInt(1, 101)
    var guess: Int
    var attempts = 0

    println("Загадано число от 1 до 100")

    while (true) {
        print("Введите вашу догадку: ")
        guess = readln().toInt()
        attempts++

        when {
            guess < secretNumber -> println("Загаданное число больше.")
            guess > secretNumber -> println("Загаданное число меньше.")
            else -> {
                println("Поздравляю! Ты угадал число: $secretNumber")
                println("Количество попыток: $attempts")
                break
            }
        }
    }
}