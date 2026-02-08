fun main() {
    var level = 0

    println("Добро пожаловать в подземелье!")
    println("Ваша цель - добраться до 5 уровня")

    while (level < 5) {
        println("\nВы находитесь на уровне $level")
        println("Доступные действия:")
        println("1 - Идти вперед")
        println("2 - Осмотреться")
        println("0 - Сдаться")

        print("Выберите действие: ")
        val choice = readln()

        when (choice) {
            "1" -> {
                level++
                println("Вы продвинулись вперед! Теперь вы на уровне $level")
            }
            "2" -> {
                println("Вы осматриваетесь вокруг... Ничего интересного.")
                continue
            }
            "0" -> {
                println("Вы сдались! Игра окончена.")
                break
            }
            else -> {
                println("Неверный ввод! Попробуйте снова.")
                continue
            }
        }
    }

    if (level == 5) {
        println("\nПоздравляем! Вы сбежали из подземелья!")
    }
}