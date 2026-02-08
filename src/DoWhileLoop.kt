fun main() {
    var number: Int
    do {
        print("Введите число больше 10: ")
        number = readln().toInt()
    } while (number <= 10)

    println("Спасибо! Вы ввели $number.")

    var password: String
    var attempts = 0

    do {
        print("Введите пароль: ")
        password = readln()
        attempts++

        if (password != "qwerty") {
            println("Неверный пароль! Попыток: $attempts")
        }
    } while (password != "qwerty" && attempts < 3)

    if (password == "qwerty") {
        println("Доступ разрешен!")
    } else {
        println("Превышено количество попыток!")
    }
}