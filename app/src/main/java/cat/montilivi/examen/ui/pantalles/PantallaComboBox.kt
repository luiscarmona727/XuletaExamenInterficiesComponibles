package cat.montilivi.examen.ui.pantalles

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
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
import cat.montilivi.examen.composables.ComboBox
import cat.montilivi.examen.dades.diesSetmana
import java.util.Calendar

/**
 * QUÉ ES: Uso del ComboBox con botones que cambian la selección.
 * SE USA: Índice seleccionado.
 * ORIGEN: componibles-stateless / ui/pantalles/PantallaComboBox.kt
 */
@Composable
fun PantallaComboBox(modifier: Modifier = Modifier) {
    var seleccionat by rememberSaveable { mutableStateOf(diesSetmana.indexOf("Dilluns")) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = "Quin dia vols l'entrega?",
            style = MaterialTheme.typography.titleMedium
        )

        ComboBox(
            opcions = diesSetmana,
            seleccionat = seleccionat,
            onSeleccionatChange = { seleccionat = it }
        )

        Text(
            text = "Entrega: ${diesSetmana[seleccionat]}",
            style = MaterialTheme.typography.bodyLarge
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {
                    seleccionat = Calendar.getInstance().get(Calendar.DAY_OF_WEEK) - 1
                }
            ) {
                Text("Avui")
            }

            Button(
                onClick = {
                    seleccionat = diesSetmana.indexOf("Diumenge")
                }
            ) {
                Text("Diumenge")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaComboBoxPreview() {
    PantallaComboBox()
}
