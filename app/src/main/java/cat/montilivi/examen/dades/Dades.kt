package cat.montilivi.examen.dades

import cat.montilivi.examen.ui.theme.Taronja

val diesSetmana = listOf(
    "Diumenge", "Dilluns", "Dimarts", "Dimecres", "Dijous", "Divendres", "Dissabte"
)

val colors = listOf(
    "Vermell", "Verd", "Blau", "Groc", "Taronja", "Lila", "Rosa", "Negre", "Blanc", "Gris"
)
val colorsInicials = listOf(false, true, false, false, true, false, false, false, true, false)

val MIDES_PIZZA = listOf("Petita", "Mitjana", "Gran")
val INGREDIENTS_PIZZA = listOf("Tonyina", "Olives", "Bolets", "Pernil", "Pinya", "Ceba")

val PIZZA_DE_LA_CASA = Pizza(mida = MIDES_PIZZA[2], ingredients = listOf(false, true, false, true, false, true), quantitat = 1)
