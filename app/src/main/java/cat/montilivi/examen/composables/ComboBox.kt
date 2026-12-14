package cat.montilivi.examen.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cat.montilivi.examen.dades.diesSetmana

/**
 * QUÉ ES: Desplegable hecho a mano.
 * SE USA: Elegir una opción entre varias.
 * ORIGEN: componibles-stateless / composables/ComboBox.kt
 */
@Composable
fun ComboBox(
    opcions: List<String>,
    seleccionat: Int,
    onSeleccionatChange: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var desplegat by rememberSaveable { mutableStateOf(false) }

    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.primaryContainer),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = opcions[seleccionat],
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 16.dp)
            )
            Button(onClick = { desplegat = !desplegat }) {
                Text(if (desplegat) "Amaga" else "Mostra")
            }
        }

        if (desplegat) {
            opcions.forEachIndexed { index, opcio ->
                val esSeleccionat = index == seleccionat
                Text(
                    text = opcio,
                    color = if (esSeleccionat) MaterialTheme.colorScheme.onPrimaryContainer
                    else MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            if (esSeleccionat) MaterialTheme.colorScheme.primaryContainer
                            else MaterialTheme.colorScheme.surfaceVariant
                        )
                        .clickable {
                            onSeleccionatChange(index)
                            desplegat = false
                        }
                        .padding(16.dp)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ComboBoxPreview() {
    var seleccionat by remember { mutableStateOf(1) }
    ComboBox(
        opcions = diesSetmana,
        seleccionat = seleccionat,
        onSeleccionatChange = { seleccionat = it }
    )
}
