import kotlin.random.Random

fun guessNumberGame() {
    val secretNumber = Random.nextInt(1, 51)
    var guess: Int
    var attempts = 0

    println("Загадано число от 1 до 50")

    while (true) {
        print("Введите вашу догадку: ")
        guess = readln().toInt()
        attempts++

        when {
            guess < secretNumber -> println("Загаданное число больше.")
            guess > secretNumber -> println("Загаданное число меньше.")
            else -> {
                println("Поздравляю! Вы угадали число: $secretNumber")
                println("Количество попыток: $attempts")
                break
            }
        }
    }
}

fun countVowels() {
    print("Введите строку: ")
    val input = readln().lowercase()

    val vowels = setOf('а', 'е', 'ё', 'и', 'о', 'у', 'ы', 'э', 'ю', 'я',
        'a', 'e', 'i', 'o', 'u', 'y')
    var count = 0

    for (char in input) {
        if (char in vowels) {
            count++
        }
    }

    println("Количество гласных букв: $count")
}

fun countdownNumbers() {
    print("Введите число N: ")
    val n = readln().toInt()

    var current = n
    while (current >= 1) {
        println(current)
        current--
    }
}

fun generatePassword() {
    val length = Random.nextInt(8, 17)
    val uppercase = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
    val lowercase = "abcdefghijklmnopqrstuvwxyz"
    val digits = "0123456789"
    val special = "!@#\$%^&*()-_=+[]{}|;:,.<>?"
    val allChars = uppercase + lowercase + digits + special

    var password = ""

    password += uppercase[Random.nextInt(uppercase.length)]
    password += lowercase[Random.nextInt(lowercase.length)]
    password += digits[Random.nextInt(digits.length)]
    password += special[Random.nextInt(special.length)]

    for (i in 4 until length) {
        password += allChars[Random.nextInt(allChars.length)]
    }

    val shuffledPassword = password.toCharArray().apply { shuffle() }.joinToString("")
    println("Сгенерированный пароль ($length символов): $shuffledPassword")
}

fun miniSurvey() {
    print("Введите ваше имя: ")
    val name = readln()

    print("Ваш любимый цвет? ")
    val answer1 = readln()

    print("Ваш любимый фильм? ")
    val answer2 = readln()

    print("Ваше хобби? ")
    val answer3 = readln()

    val feedbacks = listOf(
        "Ты крутой!", "Хорошая работа!", "Отличные ответы!",
        "Интересные предпочтения!", "Спасибо за участие!",
        "Очень познавательно!", "Классный вкус!"
    )

    val randomFeedback = feedbacks[Random.nextInt(feedbacks.size)]

    println("Имя: $name")
    println("1. Любимый цвет: $answer1")
    println("2. Любимый фильм: $answer2")
    println("3. Хобби: $answer3")
    println("Отзыв: $randomFeedback")
}

fun sumNumbers() {
    print("Введите число N: ")
    val n = readln().toInt()

    var sum = 0
    for (i in 1..n) {
        sum += i
    }

    println("Сумма чисел от 1 до $n: $sum")
}

fun diceRolls() {
    for (i in 1..10) {
        val dice = Random.nextInt(1, 7)
        println("Бросок $i: $dice")
    }
}

fun slotMachine() {
    val slot1 = Random.nextInt(0, 6)
    val slot2 = Random.nextInt(0, 6)
    val slot3 = Random.nextInt(0, 6)

    println("| $slot1 | $slot2 | $slot3 |")

    if (slot1 == slot2 && slot2 == slot3) {
        println("Джекпот!")
    }
}

fun bankAccount() {
    var balance = Random.nextInt(100, 1001)
    var day = 1

    println("Начальный баланс: $balance рублей")

    while (balance > 0) {
        val withdrawal = Random.nextInt(10, 101)

        if (withdrawal > balance) {
            println("День $day: Снятие $withdrawal рублей. Баланс: 0 рублей")
            balance = 0
        } else {
            balance -= withdrawal
            println("День $day: Снято $withdrawal рублей. Остаток: $balance рублей")
        }

        day++
    }

    println("Счет пуст!")
}

fun weatherForecast() {
    val daysOfWeek = listOf("Понедельник", "Вторник", "Среда", "Четверг",
        "Пятница", "Суббота", "Воскресенье")

    val temperatures = mutableListOf<Int>()
    val coldDays = mutableListOf<String>()

    for (i in daysOfWeek.indices) {
        val temp = Random.nextInt(-10, 31)
        temperatures.add(temp)
        println("${daysOfWeek[i]}: $temp°C")

        if (temp < 0) {
            coldDays.add(daysOfWeek[i])
        }
    }

    if (coldDays.isNotEmpty()) {
        println("Дни с отрицательной температурой: ${coldDays.joinToString(", ")}")
    }
}

fun main() {
    guessNumberGame()
    countVowels()
    countdownNumbers()
    generatePassword()
    miniSurvey()
    sumNumbers()
    diceRolls()
    slotMachine()
    bankAccount()
    weatherForecast()
}