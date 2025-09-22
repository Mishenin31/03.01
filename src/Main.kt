//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    println("Введите количество строк:")
    val rows = readLine()?.toIntOrNull() ?: return
    println("Введите количество столбцов:")
    val cols = readLine()?.toIntOrNull() ?: return

    val array = Array(rows) { IntArray(cols) }

    println("Введите ${rows * cols} трехзначных чисел (числа могут повторяться):")
    for (i in 0 until rows) {
        for (j in 0 until cols) {
            val number = readLine()?.toIntOrNull()
            if (number == null || number < 100 || number > 999) {
                println("Ошибка: введите корректное трехзначное число.")
                return
            }
            array[i][j] = number
        }
    }

    // Подсчет различных цифр
    val uniqueDigits = mutableSetOf<Char>()
    for (i in 0 until rows) {
        for (j in 0 until cols) {
            uniqueDigits.addAll(array[i][j].toString().toCharArray().toList())
        }
    }

    // Вывод двумерного массива
    println("Двумерный массив:")
    for (row in array) {
        println(row.joinToString(" "))
    }

    // Вывод количества различных цифр
    println("В массиве использовано ${uniqueDigits.size} различных цифр.")
}
