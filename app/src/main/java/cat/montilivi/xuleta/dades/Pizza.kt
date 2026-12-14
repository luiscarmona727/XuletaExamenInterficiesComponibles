package cat.montilivi.xuleta.dades

data class Pizza(
    val mida: String = MIDES_PIZZA[1],
    val ingredients: List<Boolean> = List(INGREDIENTS_PIZZA.size) { false },
    val quantitat: Int = 1
)
