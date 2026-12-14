//1]

// Статусы прохождения теста
enum class TestStatus {
    PASSED,
    BROKEN,
    FAILED
}

// Типы жилой недвижимости с человекочитаемыми названиями
enum class RealEstateType(val code: String, val title: String) {
    APARTMENT("apartment", "Квартира"),
    ROOM("room", "Комната"),
    HOUSE("house", "Дом"),
    TOWNHOUSE("townhouse", "Таунхаус"),
    STUDIO("studio", "Студия"),
    COTTAGE("cottage", "Коттедж");

    val titleLength: Int
        get() = title.length
}

// Планеты солнечной системы: название, расстояние до Солнца (а.е.), вес (кг)
enum class Planet(
    val title: String,
    val distanceAu: Double,
    val weightKg: Double
) {
    MERCURY("Меркурий", 0.39, 3.301e23),
    VENUS("Венера", 0.72, 4.867e24),
    EARTH("Земля", 1.00, 5.972e24),
    MARS("Марс", 1.52, 6.417e23),
    JUPITER("Юпитер", 5.20, 1.898e27),
    SATURN("Сатурн", 9.58, 5.683e26),
    URANUS("Уран", 19.20, 8.681e25),
    NEPTUNE("Нептун", 30.05, 1.024e26)
}

//2

fun printRealEstateTypesSorted() {
    RealEstateType.entries
        .sortedBy { it.titleLength }
        .forEach { println(it.title) }
}

//3

fun runTest(action: () -> Unit): TestStatus {
    return try {
        action()
        TestStatus.PASSED
    } catch (e: AssertionError) {
        TestStatus.FAILED
    } catch (e: Exception) {
        TestStatus.BROKEN
    }
}

//4

fun findPlanet(predicate: (Planet) -> Boolean): Planet {
    return Planet.entries.firstOrNull(predicate)
        ?: throw NoSuchElementException("Не найдено ни одной планеты, удовлетворяющей условию")
}