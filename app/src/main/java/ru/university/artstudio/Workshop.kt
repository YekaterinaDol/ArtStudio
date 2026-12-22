package ru.university.artstudio
data class Workshop(
    val id: Int,
    val title: String,
    val category: String,
    val date: String,
    val duration: String,
    val master: String,
    val materials: String,
    val price: Int
)

val workshops = listOf(
    Workshop(1, "Рисование акрилом", "Рисование", "16 января, 12:00", "2,5 часа", "Бота", "Холст, акриловые краски, кисти", 10000),
    Workshop(2, "Свеча-коктейль", "Свечи", "16 января, 15:00", "1,5 часа", "Екатерина", "Гелевый воск, бокал, фитиль, декор", 10000),
    Workshop(3, "Новогодний венок", "Декор", "17 января, 11:00", "2 часа", "Кристина", "Основа для венка, хвоя, ленты, игрушки", 12000),
    Workshop(4, "Украшения из натуральных камней", "Украшения", "23 января, 14:00", "2 часа", "Екатерина", "Натуральные камни, нить, фурнитура", 15000),
    Workshop(5, "Пряничный домик", "Кулинария", "24 января, 13:00", "2 часа", "Кристина", "Пряничные заготовки, глазурь, посыпки", 13500)
)

val categories = listOf("Все", "Рисование", "Свечи", "Декор", "Украшения", "Кулинария")

fun filterWorkshops(list: List<Workshop>, category: String): List<Workshop> =
    if (category == "Все") list else list.filter { it.category == category }