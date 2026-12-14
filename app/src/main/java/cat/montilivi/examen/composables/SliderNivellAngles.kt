package cat.montilivi.examen.composables

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cat.montilivi.examen.dades.NivellAngles
import kotlin.math.roundToInt

/**
 * QUÉ ES: Slider de 3 posiciones sobre un enum.
 * SE USA: Niveles o valoraciones.
 * ORIGEN: componibles-stateless / composables/SliderNivellAngles.kt
 */
@Composable
fun SliderNivellAngles(
    nivell: NivellAngles,
    onNivellChange: (NivellAngles) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Slider(
            value = nivell.ordinal.toFloat(),
            onValueChange = { valor ->
                val index = valor.roundToInt().coerceIn(0, NivellAngles.entries.lastIndex)
                onNivellChange(NivellAngles.entries[index])
            },
            valueRange = 0f..2f,
            steps = 1
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            NivellAngles.entries.forEach { n ->
                Text(text = n.nom)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SliderNivellAnglesPreview() {
    var nivell by remember { mutableStateOf(NivellAngles.MITJA) }
    SliderNivellAngles(nivell = nivell, onNivellChange = { nivell = it })
}
