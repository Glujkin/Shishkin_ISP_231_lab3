fun main() {
    var number = 1
    while (number <= 5) {
        println("Число: $number")
        number++
    }

    var count = 1
    while (count <= 10) {
        if (count == 5) {
            println("Найдено число 5, выход!")
            break
        }
        println("Текущее число: $count")
        count++
    }

    var num = 0
    while (num < 10) {
        num++
        if (num == 3) {
            continue
        }
        println("Число: $num")
    }

    var input: String
    while (true) {
        print("Введите сообщение (выход - для завершения): ")
        input = readln()
        if (input == "выход") {
            break
        }
        println("Вы ввели: $input")
    }

    var letter = 'A'
    while (letter <= 'Z') {
        print(letter)
        letter++
    }
    println()
}