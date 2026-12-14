package cat.montilivi.xuleta.ui.pantalles

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cat.montilivi.xuleta.composables.ComptadorAmbLimits
import cat.montilivi.xuleta.composables.MultiSelector
import cat.montilivi.xuleta.composables.SelectorStateless
import cat.montilivi.xuleta.dades.INGREDIENTS_PIZZA
import cat.montilivi.xuleta.dades.MIDES_PIZZA
import cat.montilivi.xuleta.dades.PIZZA_DE_LA_CASA
import cat.montilivi.xuleta.dades.Pizza

/**
 * QUÉ ES: Configurador completo con resumen y precio.
 * SE USA: data class como estado + copy().
 * ORIGEN: componibles-stateless / ui/pantalles/PantallaPizza.kt
 */
private val PREUS_BASE = listOf(8, 10, 12)
private const val PREU_EXTRA = 1

fun resum(pizza: Pizza): String {
    val plural = pizza.quantitat > 1
    val nomPizza = if (plural) "pizzes" else "pizza"
    val mida = pizza.mida.lowercase().let { if (plural) "${it}s" else it }
    val extres = INGREDIENTS_PIZZA
        .filterIndexed { i, _ -> pizza.ingredients[i] }
        .map { it.lowercase() }

    val textExtres = when (extres.size) {
        0 -> "sense extres"
        1 -> "amb ${extres[0]}"
        else -> "amb ${extres.dropLast(1).joinToString(", ")} i ${extres.last()}"
    }
    return "${pizza.quantitat} $nomPizza $mida $textExtres"
}

fun preu(pizza: Pizza): Int {
    val extres = pizza.ingredients.count { it }
    val preuBase = PREUS_BASE[MIDES_PIZZA.indexOf(pizza.mida)]
    return (preuBase + extres * PREU_EXTRA) * pizza.quantitat
}

@Composable
fun PantallaPizza(modifier: Modifier = Modifier) {
    var pizza by remember { mutableStateOf(Pizza()) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.Start
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(text = "Mida", style = MaterialTheme.typography.bodyLarge)
            SelectorStateless(
                opcions = MIDES_PIZZA,
                seleccionat = pizza.mida,
                onSeleccionatChange = { pizza = pizza.copy(mida = it) }
            )
        }

        MultiSelector(
            opcions = INGREDIENTS_PIZZA,
            seleccions = pizza.ingredients,
            onSeleccionsChange = { pizza = pizza.copy(ingredients = it) },
            titol = "Ingredients extra"
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(text = "Quantitat", style = MaterialTheme.typography.bodyLarge)
            ComptadorAmbLimits(
                valor = pizza.quantitat,
                onValorChange = { pizza = pizza.copy(quantitat = it) },
                minim = 1,
                maxim = 10
            )
        }

        Text(text = resum(pizza), style = MaterialTheme.typography.bodyLarge)

        Text(
            text = "Preu: ${preu(pizza)} euros",
            style = MaterialTheme.typography.titleLarge
        )

        Button(onClick = { pizza = PIZZA_DE_LA_CASA }) {
            Text("Pizza de la casa")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaPizzaPreview() {
    PantallaPizza()
}
