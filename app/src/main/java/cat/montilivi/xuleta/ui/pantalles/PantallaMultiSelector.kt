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
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cat.montilivi.xuleta.composables.MultiSelector
import cat.montilivi.xuleta.dades.colors
import cat.montilivi.xuleta.dades.colorsInicials

/**
 * QUÉ ES: Uso del MultiSelector con 'Tots' y 'Cap'.
 * SE USA: List<Boolean> y filterIndexed.
 * ORIGEN: componibles-stateless / ui/pantalles/PantallaMultiSelector.kt
 */
@Composable
fun PantallaMultiSelector(modifier: Modifier = Modifier) {
    var seleccions by rememberSaveable { mutableStateOf(colorsInicials) }

    val triats = colors.filterIndexed { i, _ -> seleccions[i] }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.Start
    ) {
        MultiSelector(
            opcions = colors,
            seleccions = seleccions,
            onSeleccionsChange = { seleccions = it },
            titol = "Tria els colors preferits"
        )

        Text(
            text = "Colors triats: ${if (triats.isEmpty()) "cap" else triats.joinToString(", ")}",
            style = MaterialTheme.typography.bodyLarge
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {
                    seleccions = colors.map { true }
                }
            ) {
                Text("Tots")
            }

            Button(
                onClick = {
                    seleccions = colors.map { false }
                }
            ) {
                Text("Cap")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaMultiSelectorPreview() {
    PantallaMultiSelector()
}
