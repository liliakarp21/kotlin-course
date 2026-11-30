package org.example.lessons.lesson23.homeworks

fun averageOfEvens(numbers: List<Int>): Double {
    require(numbers.isNotEmpty()) { "Список не должен быть пустым" }
    val evens = numbers.filter { it % 2 == 0 }
    require(evens.isNotEmpty()) { "В списке нет чётных чисел" }
    return evens.average()
}

val averageOfEvensAnon = fun(numbers: List<Int>): Double {
    require(numbers.isNotEmpty()) { "Список не должен быть пустым" }
    val evens = numbers.filter { it % 2 == 0 }
    require(evens.isNotEmpty()) { "В списке нет чётных чисел" }
    return evens.average()
}

val averageOfEvensTyped: (List<Int>) -> Double = { numbers ->
    require(numbers.isNotEmpty()) { "Список не должен быть пустым" }
    val evens = numbers.filter { it % 2 == 0 }
    require(evens.isNotEmpty()) { "В списке нет чётных чисел" }
    evens.average()
}

val averageOfEvensInferred = { numbers: List<Int> ->
    require(numbers.isNotEmpty()) { "Список не должен быть пустым" }
    val evens = numbers.filter { it % 2 == 0 }
    require(evens.isNotEmpty()) { "В списке нет чётных чисел" }
    evens.average()
}

fun digitSum(number: Long): Int {
    require(number > 0) { "Число должно быть больше нуля" }
    return number.toString().sumOf { it.digitToInt() }
}

val digitSumAnon = fun(number: Long): Int {
    require(number > 0) { "Число должно быть больше нуля" }
    return number.toString().sumOf { it.digitToInt() }
}

val digitSumTyped: (Long) -> Int = { number ->
    require(number > 0) { "Число должно быть больше нуля" }
    number.toString().sumOf { it.digitToInt() }
}

val digitSumInferred = { number: Long ->
    require(number > 0) { "Число должно быть больше нуля" }
    number.toString().sumOf { it.digitToInt() }
}

fun List<Int>.duplicates(): Set<Int> =
    groupingBy { it }.eachCount().filterValues { it > 1 }.keys

val duplicatesAnon = fun(numbers: List<Int>): Set<Int> =
    numbers.groupingBy { it }.eachCount().filterValues { it > 1 }.keys

val duplicatesTyped: (List<Int>) -> Set<Int> = { numbers ->
    numbers.groupingBy { it }.eachCount().filterValues { it > 1 }.keys
}

val duplicatesInferred = { numbers: List<Int> ->
    numbers.groupingBy { it }.eachCount().filterValues { it > 1 }.keys
}

fun main() {

    println(averageOfEvens(listOf(1, 2, 3, 4, 5, 6)))   // 4.0
    println(averageOfEvens(listOf(2, 4, 6)))             // 4.0
    println(averageOfEvens(listOf(-2, -4, 5)))           // -3.0
    println(averageOfEvensAnon(listOf(10, 20, 30)))      // 20.0
    println(averageOfEvensTyped(listOf(1, 3, 5, 8)))     // 8.0
    println(averageOfEvensInferred(listOf(2, 2, 2)))     // 2.0

    // Пустой список — должно упасть с IllegalArgumentException
    runCatching { averageOfEvens(emptyList()) }
        .onFailure { println("Ожидаемая ошибка: ${it.message}") }

    // Список без чётных — тоже ошибка
    runCatching { averageOfEvens(listOf(1, 3, 5)) }
        .onFailure { println("Ожидаемая ошибка: ${it.message}") }

    println(digitSum(12345))        // 15
    println(digitSum(9))            // 9
    println(digitSum(1_000_000))    // 1
    println(digitSum(999_999_999))  // 81
    println(digitSumAnon(123))      // 6
    println(digitSumTyped(456))     // 15
    println(digitSumInferred(789))  // 24

    runCatching { digitSum(0) }
        .onFailure { println("Ожидаемая ошибка: ${it.message}") }
    runCatching { digitSum(-5) }
        .onFailure { println("Ожидаемая ошибка: ${it.message}") }

    val data1 = listOf(1, 2, 2, 3, 3, 3, 4)
    println(data1.duplicates())          // [2, 3]
    println(duplicatesAnon(data1))       // [2, 3]
    println(duplicatesTyped(data1))      // [2, 3]
    println(duplicatesInferred(data1))   // [2, 3]

    println(listOf(1, 2, 3).duplicates())        // []
    println(listOf(5, 5, 5, 5).duplicates())     // [5]
    println(listOf(-1, -1, 0, 0, 1).duplicates())// [-1, 0]
    println(emptyList<Int>().duplicates())       // []
}