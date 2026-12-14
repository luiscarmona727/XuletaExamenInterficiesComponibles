package cat.montilivi.xuleta.composables

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cat.montilivi.xuleta.dades.colors
import cat.montilivi.xuleta.dades.colorsInicials

/**
 * QUÉ ES: Lista de Switch con selección múltiple.
 * SE USA: Elegir varias opciones; colores y estilo configurables.
 * ORIGEN: componibles-stateless / composables/MultiSelector.kt
 */
@Composable
fun MultiSelector(
    opcions: List<String>,
    seleccions: List<Boolean>,
    onSeleccionsChange: (List<Boolean>) -> Unit,
    modifier: Modifier = Modifier,
    titol: String? = null,
    colorVora: Color = MaterialTheme.colorScheme.outline,
    colorText: Color = MaterialTheme.colorScheme.onSurface,
    colorTextSeleccionada: Color = MaterialTheme.colorScheme.primary,
    estilText: TextStyle = MaterialTheme.typography.bodyLarge
) {
    require(opcions.size == seleccions.size) {
        "Hi ha d'haver una selecció per cada opció"
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .border(1.dp, colorVora, MaterialTheme.shapes.medium)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        if (titol != null) {
            Text(
                text = titol,
                color = colorText,
                style = MaterialTheme.typography.titleMedium
            )
        }

        opcions.forEachIndexed { index, opcio ->
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Switch(
                    checked = seleccions[index],
                    onCheckedChange = { marcat ->
                        val novesSeleccions = seleccions.mapIndexed { i, valor ->
                            if (i == index) marcat else valor
                        }
                        onSeleccionsChange(novesSeleccions)
                    }
                )
                Text(
                    text = opcio,
                    color = if (seleccions[index]) colorTextSeleccionada else colorText,
                    fontWeight = if (seleccions[index]) FontWeight.Bold else FontWeight.Normal,
                    style = estilText,
                    modifier = Modifier.padding(start = 16.dp)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MultiSelectorPreview() {
    var seleccions by remember { mutableStateOf(colorsInicials) }
    MultiSelector(
        opcions = colors,
        seleccions = seleccions,
        onSeleccionsChange = { seleccions = it },
        titol = "Tria els colors preferits"
    )
}
